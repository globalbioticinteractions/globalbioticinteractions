package org.eol.globi.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.StopWatch;
import org.apache.commons.text.StringEscapeUtils;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.BasicResponseHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class CypherUtil {
    public static final String CYPHER_VERSION_5 = "5";

    private static final Logger LOG = LoggerFactory.getLogger(CypherUtil.class);

    private static String executeCypherQuery(CypherQuery query) throws IOException {
        HttpPost httpPost = getCypherRequest(query);
        LOG.info("sending post request to [{}]", httpPost.getURI());
        BasicResponseHandler responseHandler = new BasicResponseHandler();
        return HttpUtil.getHttpClient().execute(httpPost, responseHandler);
    }

    private static HttpPost getCypherRequest(CypherQuery query) throws UnsupportedEncodingException {
        HttpPost httpPost = new HttpPost(getCypherURI());
        HttpUtil.addJsonHeaders(httpPost);
        String queryJson = toJson(query);
        LOG.info(queryJson);
        httpPost.setEntity(new StringEntity(queryJson));
        return httpPost;
    }

    private static String getCypherURI() {
        String value = System.getProperty("neo4j.cypher.uri");
        return StringUtils.isBlank(value)
                ? "http://localhost:7474/db/neo4j/tx/commit"
                : StringUtils.trim(value);
    }

    public static String toJson(CypherQuery cypherQuery) {

        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode req = objectMapper.createObjectNode();

        ArrayNode statements = objectMapper.createArrayNode();
        req.set("statements", statements);

        ObjectNode statementObj = objectMapper.createObjectNode();
        statementObj.put("statement", StringEscapeUtils.escapeJava(cypherQuery.renderVersionedQuery()));
        statements.add(statementObj);


        ObjectNode parameters = objectMapper.createObjectNode();
        statementObj.set("parameters", parameters);
        for (Map.Entry<String, String> entry : cypherQuery.getParams().entrySet()) {
            parameters.put(
                    StringEscapeUtils.escapeJava(entry.getKey()),
                    StringEscapeUtils.escapeJava(entry.getValue())
            );
        }
        return req.toString();
    }

    public static String executeRemote(CypherQuery query) throws IOException {
        StopWatch stopWatch = logQueryStart(query);
        String result = executeCypherQuery(query);
        logQueryFinish(query, stopWatch);
        return result;
    }

    private static void logQuery(CypherQuery query, String status) {
        LOG.info(status + " query: [" + query.renderVersionedQuery() + "] with params [" + query.getParams() + "]");
    }

    private static void logSlowQuery(CypherQuery query, String status) {
        LOG.warn(status + " query: [" + query.renderVersionedQuery() + "] with params [" + query.getParams() + "]");
    }

    public static HttpResponse execute(CypherQuery cypherQuery) throws IOException {
        StopWatch stopWatch = logQueryStart(cypherQuery);
        HttpPost req = getCypherRequest(cypherQuery);
        logQueryFinish(cypherQuery, stopWatch);
        return HttpUtil.getHttpClient().execute(req);
    }

    private static void logQueryFinish(CypherQuery cypherQuery, StopWatch stopWatch) {
        stopWatch.stop();
        long delayMs = stopWatch.getTime(TimeUnit.MILLISECONDS);
        logQuery(cypherQuery, "completed (" + delayMs + "ms)");
        if (delayMs > 5 * 60 * 1000) {
            logSlowQuery(cypherQuery, "slow (" + delayMs + "ms)");
        }
    }

    private static StopWatch logQueryStart(CypherQuery cypherQuery) {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        logQuery(cypherQuery, "executing");
        return stopWatch;
    }
}
