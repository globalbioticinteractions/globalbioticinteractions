package org.eol.globi.server;

import com.fasterxml.jackson.databind.JsonNode;
import org.apache.commons.lang3.RegExUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.eol.globi.domain.PropertyAndValueDictionary;
import org.eol.globi.server.util.RequestHelper;
import org.eol.globi.server.util.ResultField;
import org.eol.globi.util.CypherQuery;
import org.eol.globi.util.CypherUtil;
import org.eol.globi.util.ExternalIdUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static org.eol.globi.server.util.ResultField.TAXON_COMMON_NAMES;
import static org.eol.globi.server.util.ResultField.TAXON_EXTERNAL_ID;
import static org.eol.globi.server.util.ResultField.TAXON_NAME;
import static org.eol.globi.server.util.ResultField.TAXON_PATH;
import static org.eol.globi.server.util.ResultField.TAXON_PATH_IDS;
import static org.eol.globi.server.util.ResultField.TAXON_PATH_RANKS;

@Controller
public class TaxonSearchImpl implements TaxonSearch {
    private static final Logger LOG = LoggerFactory.getLogger(TaxonSearchImpl.class);

    public static final Map<String, String> NO_PROPERTIES = Collections.emptyMap();

    @RequestMapping(value = "/findTaxon/{taxonName}", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public Map<String, String> findTaxon(@PathVariable("taxonName") final String taxonName) throws IOException {
        return toMap(findTaxonProxy(taxonName));
    }

    public Map<String, String> toMap(String response) throws IOException {
        JsonNode rowsAndMetas = RequestHelper.getRowsAndMetas(response);
        Map<String, String> props = NO_PROPERTIES;

        if (rowsAndMetas != null && !rowsAndMetas.isEmpty()) {
            props = new HashMap<>();
            JsonNode rowAndMeta = rowsAndMetas.get(0);
            JsonNode row = RequestHelper.getRow(rowAndMeta);
            props.put(PropertyAndValueDictionary.NAME, textOrEmpty(row, 0));
            props.put(PropertyAndValueDictionary.COMMON_NAMES, textOrEmpty(row, 1));
            props.put(PropertyAndValueDictionary.PATH, textOrEmpty(row, 2));
            final String externalId = textOrEmpty(row, 3);
            props.put(PropertyAndValueDictionary.EXTERNAL_ID, externalId);

            final String externalURL = textOrEmpty(row, 4);
            if (StringUtils.isNotBlank(externalId) && StringUtils.isBlank(externalURL)) {
                props.put(PropertyAndValueDictionary.EXTERNAL_URL, StringUtils.defaultString(ExternalIdUtil.urlForExternalId(externalId)));
            } else {
                props.put(PropertyAndValueDictionary.EXTERNAL_URL, externalURL);
            }

            props.put(PropertyAndValueDictionary.THUMBNAIL_URL, textOrEmpty(row, 5));
        }
        return props;
    }

    public String textOrEmpty(JsonNode first, int index) {
        return StringUtils.defaultString(textOrNull(first, index));
    }

    public String textOrNull(JsonNode first, int i) {
        return first.hasNonNull(i) ? first.get(i).asText() : null;
    }

    public String findTaxonProxy(@PathVariable("taxonName") final String taxonName) throws IOException {
        CypherQuery cypherQuery = findTaxonQuery(taxonName);
        return CypherUtil.executeRemote(cypherQuery);
    }

    public CypherQuery findTaxonQuery(String taxonName) {
        return new CypherQuery(queryPrefix() +
                returnClause(), paramForName(taxonName));
    }

    public HashMap<String, String> paramForName(@PathVariable("taxonName") final String taxonName) {
        return new HashMap<String, String>() {
            {
                put("taxonPathQuery", taxonName);
                put("taxonName", taxonName);
            }
        };
    }

    public Map<String, String> findTaxonWithImage(final String taxonName) throws IOException {
        CypherQuery cypherQuery = findTaxonWithImageQuery(taxonName);
        return toMap(CypherUtil.executeRemote(cypherQuery));
    }

    public CypherQuery findTaxonWithImageQuery(String taxonName) {
        CypherQuery cypherQuery = new CypherQuery(queryPrefix()
                + " AND taxon." + PropertyAndValueDictionary.THUMBNAIL_URL + " IS NOT NULL " +
                "AND NOT isEmpty(taxon." + PropertyAndValueDictionary.THUMBNAIL_URL + ") " +
                returnClause(), paramForName(taxonName));
        return cypherQuery;
    }

    @Override
    public Collection<String> findTaxonIds(String scientificName) throws IOException {
        return TaxonSearchUtil.linksForTaxonName(
                scientificName,
                null,
                node -> {
                    String link = null;
                    String externalId = textOrNull(node, 0);
                    String externalUrl = textOrNull(node, 1);
                    if (StringUtils.isNotBlank(externalId)) {
                        link = externalId;
                    } else if (StringUtils.isNotBlank(externalUrl)) {
                        link = externalUrl;
                    }
                    return link;
                });
    }

    @RequestMapping(value = "/findCloseMatches", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public CypherQuery findCloseMatches(@RequestParam("taxonName") final String taxonName, HttpServletRequest request) throws IOException {
        return findCloseMatchesForCommonAndScientificNames(taxonName, request);
    }

    @RequestMapping(value = "/findCloseMatchesForTaxon/{taxonName}", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public CypherQuery findCloseMatchesForCommonAndScientificNames(@PathVariable("taxonName") final String taxonName, HttpServletRequest request) throws IOException {

        StringBuilder exactQuery = new StringBuilder("MATCH (taxon:Taxon {name: $taxonName}) ");
        String luceneQuery = buildLuceneQuery(taxonName, "name");
        StringBuilder fuzzyQuery = new StringBuilder("CALL db.index.fulltext.queryNodes('taxonNameSuggestions', '" + luceneQuery + "') YIELD node as taxon ");

        Map<ResultField, String> selectors = new HashMap<ResultField, String>() {
            {
                put(TAXON_NAME, "taxon.name");
                put(TAXON_COMMON_NAMES, "taxon.commonNames");
                put(TAXON_PATH, "taxon.path");
                put(TAXON_EXTERNAL_ID, "taxon.externalId");
                put(TAXON_PATH_IDS, "taxon.pathIds");
                put(TAXON_PATH_RANKS, "taxon.pathNames");
            }
        };

        ResultField[] returnFieldsCloseMatches = new ResultField[]{TAXON_NAME,
                TAXON_COMMON_NAMES,
                TAXON_PATH,
                TAXON_PATH_IDS
        };

        List<String> requestedFields = new ArrayList<String>();
        if (request != null) {
            requestedFields.addAll(CypherQueryBuilder.collectRequestedFields(request.getParameterMap()));
        }

        CypherReturnClauseBuilder.appendReturnClauseDistinctz(
                exactQuery,
                CypherReturnClauseBuilder.actualReturnFields(requestedFields, Arrays.asList(returnFieldsCloseMatches), selectors.keySet()),
                selectors);

        CypherReturnClauseBuilder.appendReturnClauseDistinctz(
                fuzzyQuery,
                CypherReturnClauseBuilder.actualReturnFields(requestedFields, Arrays.asList(returnFieldsCloseMatches), selectors.keySet()),
                selectors);

        return CypherQueryBuilder.createPagedQuery(request,
                new CypherQuery(exactQuery + " LIMIT 1 UNION " + fuzzyQuery,
                        new TreeMap<String, String>() {{
                            put("taxonName", taxonName);
                        }},
                        CypherUtil.CYPHER_VERSION_5,
                        0L,
                        30L
                ), 30);
    }

    @RequestMapping(value = "/taxonLinks/**", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public Collection<String> taxonLinks2(HttpServletRequest request) throws IOException {
        String path = getEscapedPathFromRequest(request);
        String taxonPath = RegExUtils.replacePattern(path, "^/taxonLinks/", "");
        return taxonLinks(taxonPath, request);
    }

    public static String getEscapedPathFromRequest(HttpServletRequest request) {
        URI uri = URI.create("http://localhost" + request.getRequestURI());
        return uri.getPath();
    }

    public Collection<String> taxonLinks(String taxonPath, HttpServletRequest request) throws IOException {
        return TaxonSearchUtil.linksForTaxonName(taxonPath, request, new TaxonSearchUtil.LinkMapper() {

            @Override
            public String linkForNode(JsonNode node) {
                String link = null;
                String externalId = textOrNull(node, 0);
                String externalUrl = textOrNull(node, 1);
                String resolvedUrl = ExternalIdUtil.urlForExternalId(externalId);
                if (StringUtils.isNotBlank(resolvedUrl)) {
                    link = resolvedUrl;
                } else if (StringUtils.isNotBlank(externalUrl)) {
                    link = externalUrl;
                }
                return link;
            }
        });
    }

    static String buildLuceneQuery(String taxonName, String propertyName) {
        StringBuilder builder = new StringBuilder();
        String[] split = StringUtils.split(taxonName, " ");
        for (int i = 0; i < split.length; i++) {
            builder.append("(");
            builder.append(QueryParser.escape(propertyName));
            builder.append(":");
            String part = split[i];
            builder.append(QueryParser.escape(part.toLowerCase()));
            builder.append("* OR ");
            builder.append(QueryParser.escape(propertyName));
            builder.append(":");
            builder.append(QueryParser.escape(part.toLowerCase()));
            builder.append("~)");
            if (i < (split.length - 1)) {
                builder.append(" AND ");
            }
        }
        String queryString = builder.toString();
        LOG.info("query: [" + queryString + "]");
        return queryString;
    }

    private String queryPrefix() {
        return "MATCH (taxon:Taxon)-[:SAME_AS*0..1]-(otherTaxon:Taxon) " +
                "WHERE (taxon.externalIds IS NOT NULL AND taxon.externalIds CONTAINS '| ' + $taxonPathQuery + ' |') " +
                "AND ((taxon.name IS NOT NULL AND taxon.name = $taxonName) " +
                "OR (otherTaxon.externalId IS NOT NULL AND otherTaxon.externalId = $taxonName)) " +
                "AND (((otherTaxon.name IS NOT NULL AND otherTaxon.name = $taxonName) " +
                "OR (otherTaxon.externalId IS NOT NULL AND otherTaxon.externalId = $taxonName))) ";
    }

    private String returnClause() {
        return "RETURN taxon.name as `" + PropertyAndValueDictionary.NAME + "`" +
                ", taxon.commonNames as `" + PropertyAndValueDictionary.COMMON_NAMES + "`" +
                ", taxon.path as `" + PropertyAndValueDictionary.PATH + "`" +
                ", taxon.externalId as `" + PropertyAndValueDictionary.EXTERNAL_ID + "`" +
                ", taxon.externalUrl as `" + PropertyAndValueDictionary.EXTERNAL_URL + "`" +
                ", taxon.thumbnailUrl as `" + PropertyAndValueDictionary.THUMBNAIL_URL +
                "` LIMIT 1";
    }
}
