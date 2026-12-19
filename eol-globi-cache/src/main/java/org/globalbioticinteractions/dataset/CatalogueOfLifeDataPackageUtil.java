package org.globalbioticinteractions.dataset;

import com.Ostermiller.util.LabeledCSVParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.output.NullOutputStream;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Triple;
import org.eol.globi.service.ResourceService;
import org.eol.globi.util.CSVTSVUtil;
import org.eol.globi.util.DateUtil;
import org.joda.time.DateTime;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CatalogueOfLifeDataPackageUtil {
    public static final String COLDP_REFERENCE = "reference.csv";
    public static final String COLDP_NAME = "name.csv";
    public static final String COLDP_NAME_USAGE = "nameusage.csv";
    public static final String COLDP_TAXON = "taxon.csv";
    public static final String COLDP_SPECIES_INTERACTIONS = "speciesinteraction.csv";

    public static JsonNode datasetFor(ResourceService origDataset, URI dataPackageConfig) throws IOException {
        try {
            InputStream config = origDataset.retrieve(dataPackageConfig);

            // try name combinations
            // https://catalogueoflife.github.io/coldp/
            List<String> extensions = Arrays.asList("csv", "tsv", "txt", "tab");

            List<String> nameCandidates = Arrays.asList("name", "Name");
            List<String> taxonCandidates = Arrays.asList("taxon", "Taxon");
            List<String> nameUsageCandidates = Arrays.asList("nameusage", "name-usage", "nameUsage", "NameUsage", "name_usage");
            List<String> speciesInteractionCandidates = Arrays.asList("speciesinteraction", "species-interaction", "speciesInteraction", "SpeciesInteraction", "species_interaction");
            List<String> referenceCandidates = Arrays.asList("reference", "Reference");

            Map<String, Triple<String, String, String[]>> namesDetected
                    = new TreeMap<String, Triple<String, String, String[]>>() {
                {
                    put(COLDP_NAME,
                            detectTableCandidates(COLDP_NAME, origDataset, nameCandidates, extensions));
                    put(COLDP_TAXON,
                            detectTableCandidates(COLDP_TAXON, origDataset, taxonCandidates, extensions));
                    put(COLDP_NAME_USAGE,
                            detectTableCandidates(COLDP_NAME_USAGE, origDataset, nameUsageCandidates, extensions));
                    put(COLDP_SPECIES_INTERACTIONS,
                            detectTableCandidates(COLDP_SPECIES_INTERACTIONS, origDataset, speciesInteractionCandidates, extensions));
                    put(COLDP_REFERENCE,
                            detectTableCandidates(COLDP_REFERENCE, origDataset, referenceCandidates, extensions));
                }
            };

            JsonNode configNode = new ObjectMapper(new YAMLFactory()).readTree(config);

            ObjectNode schema = new ObjectMapper().createObjectNode();
            setContext(schema);
            JsonNode citationNode = configNode.at("/citation");
            schema.put("citation", citationNode.isMissingNode() ? "Some Citation To Be Replaced" : citationNode.asText());
            schema.put("format", "application/coldp");
            ArrayNode tables = new ObjectMapper().createArrayNode();
            schema.set("tables", tables);

            List<String> candidateTables = Arrays.asList(
                    COLDP_REFERENCE,
                    COLDP_NAME,
                    COLDP_NAME_USAGE,
                    COLDP_TAXON,
                    COLDP_SPECIES_INTERACTIONS
            );
            TreeMap<String, String> foreignKeyRegistry = new TreeMap<>();

            for (String candidateTable : candidateTables) {
                Triple<String, String, String[]> nameColumnPair = namesDetected.get(candidateTable);
                if (nameColumnPair != null) {
                    String baseFilename = nameColumnPair.getLeft();
                    String detectedFilename = nameColumnPair.getMiddle();
                    String[] columnNames = nameColumnPair.getRight();
                    if (detectedFilename != null && columnNames != null) {
                        ObjectNode tableMetadata = new ObjectMapper().createObjectNode();
                        addHeader(configNode, tableMetadata);
                        appendTableMetadata(
                                baseFilename,
                                tableMetadata,
                                detectedFilename,
                                columnNames,
                                foreignKeyRegistry
                        );
                        tables.add(tableMetadata);
                    }
                }
            }

            return schema;
        } catch (IOException e) {
            throw new IOException("failed to handle", e);
        }
    }

    private static String primaryKeyFor(String baseFilename) {
        Map<String, String> primaryKeyMap = new TreeMap<String, String>() {{
            put(COLDP_REFERENCE, "referenceId");
            put(COLDP_NAME, "nameId");
            put(COLDP_NAME_USAGE, "taxonId");
            put(COLDP_TAXON, "taxonId");
        }};
        return primaryKeyMap.get(baseFilename);
    }

    private static ObjectNode appendTableMetadata(
            String baseFilename,
            ObjectNode tableNode,
            String detectedFilename,
            String[] columnNames,
            Map<String, String> foreignKeyRegistry) throws JsonProcessingException {
        tableNode.put("url", detectedFilename);
        String delimiter = StringUtils.endsWithIgnoreCase(detectedFilename, "csv") ? "," : "\t";
        tableNode.put("delimiter", delimiter);
        tableNode.put("headerRowCount", 1);
        ArrayNode nullValues = new ObjectMapper().createArrayNode();
        nullValues.add("");
        if (COLDP_SPECIES_INTERACTIONS.equals(baseFilename)) {
            nullValues.add("-1");
        };
        tableNode.put("null", nullValues);
        ArrayNode columns = new ObjectMapper().createArrayNode();
        for (String columnName : columnNames) {
            ObjectNode columnDefinition = new ObjectMapper().createObjectNode();
            Map<String, String> columnMapper = createColumnMapper(baseFilename);
            columnDefinition.put("name",
                    columnMapper.getOrDefault(columnName, columnName)
            );
            columnDefinition.put("titles", columnName);
            columnDefinition.put("datatype", "string");
            columns.add(columnDefinition);
        }
        ObjectNode tableSchema = new ObjectMapper().createObjectNode();

        String primaryKey = primaryKeyFor(baseFilename);
        if (StringUtils.isNoneBlank(primaryKey)) {
            tableSchema.put("primaryKey", primaryKey);
            foreignKeyRegistry.put(primaryKey, detectedFilename);
        }
        if (!Arrays.asList(COLDP_REFERENCE, COLDP_NAME).contains(baseFilename)) {
            ArrayNode foreignKeys = foreignKeysFor(foreignKeyRegistry, baseFilename);
            tableSchema.put("foreignKeys", foreignKeys);
        }
        tableSchema.put("columns", columns);
        tableNode.put("tableSchema", tableSchema);
        return tableNode;
    }

    private static Map<String, String> createColumnMapper(String baseFilename) {
        Map<String, Map<String, String>> columnMapForTable = new TreeMap<String, Map<String, String>>() {{
            put(COLDP_NAME, new TreeMap<String, String>() {{
                put("ID", "nameId");
                put("id", "nameId");
                put("scientificName", "taxonName");
                put("authorship", "taxonAuthorship");
                put("rank", "taxonRankName");
                put("genus", "taxonGenusName");
                put("infragenericEpithet", "taxonInfragenericEpithetName");
                put("specificEpithet", "taxonSpecificEpithetName");
                put("infraspecificEpithet", "taxonInfraspecificEpithetName");
            }});
            put(COLDP_TAXON, new TreeMap<String, String>() {{
                put("ID", "taxonId");
                put("id", "taxonId");
                put("nameID", "nameId");
            }});
            put(COLDP_REFERENCE, new TreeMap<String, String>() {{
                put("ID", "referenceId");
                put("id", "referenceId");
                put("citation", "referenceCitation");
                put("doi", "referenceDoi");
            }});
            put(COLDP_SPECIES_INTERACTIONS, new TreeMap<String, String>() {{
                put("taxonID", "sourceTaxonId");
                put("relatedTaxonID", "targetTaxonId");
                put("relatedTaxonScientificName", "targetTaxonName");
                put("type", "interactionTypeName");
                put("referenceID", "referenceId");
            }});
        }};
        return columnMapForTable.getOrDefault(baseFilename, Collections.emptyMap());
    }

    private static ArrayNode foreignKeysFor(Map<String, String> foreignKeyRegistry, String baseFilename) {
        ArrayNode foreignKeys = new ObjectMapper().createArrayNode();
        if (COLDP_SPECIES_INTERACTIONS.equals(baseFilename)) {
            String taxonIdResource = foreignKeyRegistry.get("taxonId");
            if (StringUtils.isNotBlank(taxonIdResource)) {
                foreignKeys.add(createForeignKeyMapping(
                        "sourceTaxonId",
                        taxonIdResource,
                        "taxonId"));
                foreignKeys.add(createForeignKeyMapping(
                        "targetTaxonId",
                        taxonIdResource,
                        "taxonId"));
            }
            String referenceIdResource = foreignKeyRegistry.get("referenceId");
            if (StringUtils.isNotBlank(referenceIdResource)) {
                foreignKeys.add(createForeignKeyMapping(
                        "referenceId",
                        referenceIdResource,
                        "referenceId"));
            }
        } else {
            String columnNameMappedFrom = "nameId";
            String resourceMappedTo = "Name.tsv";
            String columnNameMappedTo = "nameId";
            ObjectNode foreignKeyMapping = createForeignKeyMapping(
                    columnNameMappedFrom,
                    resourceMappedTo,
                    columnNameMappedTo);
            foreignKeys.add(foreignKeyMapping);
        }
        return foreignKeys;
    }

    private static ObjectNode createForeignKeyMapping(String columnNameMappedFrom,
                                                      String resourceMappedTo,
                                                      String columnNameMappedTo) {
        ObjectNode foreignKeyMapping = new ObjectMapper().createObjectNode();
        foreignKeyMapping.put("columnReference", columnNameMappedFrom);
        ObjectNode reference = new ObjectMapper().createObjectNode();
        reference.put("resource", resourceMappedTo);
        reference.put("columnReference", columnNameMappedTo);
        foreignKeyMapping.put("reference", reference);
        return foreignKeyMapping;
    }

    private static void addHeader(JsonNode configNode, ObjectNode tableNode) throws JsonProcessingException {
        setContext(tableNode);
        setBibliographicCitation(tableNode, configNode);
    }

    private static void setContext(ObjectNode tableNode) throws JsonProcessingException {
        String header = "{\"@context\" : [ \"http://www.w3.org/ns/csvw\", {\"@language\" : \"en\"} ],\"rdfs:comment\" : [ \"inspired by https://www.w3.org/TR/2015/REC-tabular-data-model-20151217/\" ]}}";
        JsonNode headerNode = new ObjectMapper().readTree(header);
        tableNode.setAll((ObjectNode) headerNode);
    }

    private static boolean isNotNameUsageSchema(TreeMap<String, String> namesDetected) {
        return namesDetected.get("nameusage.csv") == null;
    }

    private static Triple<String, String, String[]> detectTableCandidates(
            String baseTableName,
            ResourceService origDataset,
            List<String> tableFilenameCandidates,
            List<String> extensions) {
        String detectedFilename = null;
        String[] columnHeaders = null;
        for (String name : tableFilenameCandidates) {
            for (String plural : Arrays.asList("", "s")) {
                for (String subfolder : Arrays.asList("", "data/")) {
                    for (String ext : extensions) {
                        String filename = subfolder + name + plural + "." + ext;
                        try (InputStream retrieve = origDataset.retrieve(URI.create("/" + filename))) {
                            if (StringUtils.equalsIgnoreCase(ext, "csv")) {
                                LabeledCSVParser labeledCSVParser = CSVTSVUtil.createLabeledCSVParser(retrieve);
                                columnHeaders = labeledCSVParser.getLabels();
                                detectedFilename = filename;
                            } else {
                                BufferedReader reader = IOUtils.toBufferedReader(new InputStreamReader(retrieve, StandardCharsets.UTF_8));
                                String firstLine = reader.readLine();
                                detectedFilename = filename;
                                columnHeaders = CSVTSVUtil.splitTSV(firstLine);
                            }
                            IOUtils.copy(retrieve, NullOutputStream.NULL_OUTPUT_STREAM);
                            break;
                        } catch (IOException ex) {
                            // ignore
                        }
                    }
                }
            }
        }
        return Triple.of(baseTableName, detectedFilename, columnHeaders);
    }

    private static void setBibliographicCitation(JsonNode jsonNode, JsonNode configNode) {
        if (jsonNode instanceof ObjectNode) {
            StringBuilder bibtexEntry = new StringBuilder();
            bibtexEntry.append("@misc{");
            String key = StringUtils.defaultIfBlank(configNode.at("/key").asText(), configNode.at("/alias").asText());

            bibtexEntry.append("ChecklistBankDataset" + key);
            appendFieldIfAvailable(bibtexEntry, "publisher", configNode.at("/publisher/organisation").asText());
            appendFieldIfAvailable(bibtexEntry, "address", configNode.at("/publisher/address").asText());
            appendFieldIfAvailable(bibtexEntry, "version", configNode.at("/version").asText());
            appendFieldIfAvailable(bibtexEntry, "url", configNode.at("/url").asText());
            appendFieldIfAvailable(bibtexEntry, "title", configNode.at("/title").asText());
            DateTime issuedDate = DateUtil.parseDateUTC(configNode.at("/issued").asText());
            JsonNode creators = configNode.at("/creator");
            StringBuilder authorString = new StringBuilder();
            for (JsonNode creator : creators) {
                appendPropertyValue(creator, "/family", authorString, " and ");
                appendPropertyValue(creator, "/given", authorString, ", ");
            }

            appendFieldIfAvailable(bibtexEntry, "author", authorString.toString());
            appendFieldIfAvailable(bibtexEntry, "year", issuedDate.getYear());
            appendFieldIfAvailable(bibtexEntry, "month", issuedDate.getMonthOfYear());
            bibtexEntry.append("}");
            ((ObjectNode) jsonNode).put("dcterms:bibliographicCitation", bibtexEntry.toString());
        }
    }

    private static void appendFieldIfAvailable(StringBuilder bibtexEntry, String fieldName, int fieldValue) {
        bibtexEntry.append(", " + fieldName + " = " + fieldValue);
    }

    private static void insertDelimiter(StringBuilder authorString, String delimiter) {
        if (authorString.length() > 0) {
            authorString.append(delimiter);
        }
    }

    private static void appendPropertyValue(JsonNode creator, String propertyPointer, StringBuilder authorString, String delimiter) {
        JsonNode property = creator.at(propertyPointer);
        if (!property.isMissingNode()
                && StringUtils.isNoneBlank(property.asText())) {
            insertDelimiter(authorString, delimiter);
            authorString.append("{");
            authorString.append(property.asText());
            authorString.append("}");
        }
    }

    private static void appendFieldIfAvailable(StringBuilder bibtexEntry, String fieldName, String fieldValue) {
        if (StringUtils.isNoneBlank(fieldValue)) {
            bibtexEntry.append(", " + fieldName + " = {" + fieldValue + "}");
        }
    }

    private static InputStream getSchemaHead() {
        return CatalogueOfLifeDataPackageUtil.class.getResourceAsStream("coldp/coldp-schema-head.json");
    }

    private static InputStream getSchemaNoneNameUsage(TreeMap<String, String> namesDetected) throws IOException {
        String schemaResource = null;
        if (namesDetected.containsKey("taxon.csv")) {
            String actualFilename = namesDetected.get("taxon.csv");
            if (StringUtils.endsWith(actualFilename, ".tsv")) {
                if (StringUtils.isNoneBlank(namesDetected.get("CitationDistribution.tsv"))) {
                    schemaResource = "coldp/coldp-schema-non-name-usage-taxonworks-geoff.json";
                } else {
                    schemaResource = "coldp/coldp-schema-non-name-usage-taxonworks.json";
                }
            } else {
                schemaResource = "coldp/coldp-schema-non-name-usage-hobern.json";
            }
        }
        if (StringUtils.isBlank(schemaResource)) {
            throw new IOException("failed to locate taxon table");
        }
        return CatalogueOfLifeDataPackageUtil.class.getResourceAsStream(schemaResource);
    }

}
