package org.eol.globi.util;

import org.apache.commons.lang3.StringUtils;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

public class CypherQuery {
    public static final Pattern LIMIT_PATTERN = Pattern.compile(".*LIMIT [0-9]+$", Pattern.CASE_INSENSITIVE);
    private final String query;

    private final Map<String, String> params;

    private final String version;
    private final Long offset;

    private final Long limit;

    public CypherQuery(String query) {
        this(query, Collections.emptyMap());
    }

    public CypherQuery(String query, Map<String, String> params) {
        this(query, params, CypherUtil.CYPHER_VERSION_5);
    }

    public CypherQuery(String query, String version) {
        this(query, Collections.emptyMap(), version);
    }

    public CypherQuery(String query, Map<String, String> params, String version) {
        this(query, params, version, 0L, 1024L);
    }

    public CypherQuery(String query, Map<String, String> params, String version, Long offset, Long limit) {
        this.query = query;
        this.params = params == null ? Collections.emptyMap() : new TreeMap<>(params);
        this.version = version;
        this.offset = offset;
        this.limit = limit;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public String getQuery() {
        return query;
    }

    public String renderQuery() {
        return (LIMIT_PATTERN.matcher(query).matches()
                ? query : appendOffsetAndLimit())
                .replaceAll("\\s+", " ");
    }

    private String appendOffsetAndLimit() {
        return query + " SKIP " + offset + " LIMIT " + limit;
    }

    public String renderVersionedQuery() {
        return ("CYPHER " + version + " " + StringUtils.trim(renderQuery()));
    }

    public String getVersion() {
        return version;
    }

    public Long getLimit() {
        return limit;
    }

    public Long getOffset() {
        return offset;
    }
}
