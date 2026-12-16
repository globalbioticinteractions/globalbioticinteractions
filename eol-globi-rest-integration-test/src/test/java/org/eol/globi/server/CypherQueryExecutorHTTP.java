package org.eol.globi.server;

import org.eol.globi.server.util.ResultFormatter;
import org.eol.globi.server.util.ResultTestFormatterFactory;
import org.eol.globi.util.CypherQuery;
import org.eol.globi.util.CypherUtil;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

public class CypherQueryExecutorHTTP {
    public static final int MAX_LIMIT = 4096;
    public static final int MAX_OFFSET = 4 * MAX_LIMIT;
    private final CypherQuery cypherQuery;

    public CypherQueryExecutorHTTP(CypherQuery cypherQuery) {
        this.cypherQuery = cypherQuery;
    }

    protected String execute(HttpServletRequest request) throws IOException {
        String type = request == null ? "json" : request.getParameter("type");
        ResultFormatter formatter = new ResultTestFormatterFactory().create(type);
        if (formatter == null) {
            throw new IOException("found unsupported return format type request for [" + type + "]");
        } else {
            if (cypherQuery.getOffset() > MAX_OFFSET || cypherQuery.getLimit() > MAX_LIMIT) {
                throw new IOException("Detected potentially expensive paging query with offset [" + cypherQuery.getOffset() + "] and limit [" + cypherQuery.getLimit() + "]. For large scale analysis, please use data products at https://globalbioticinteractions.org/data instead of this Web API.");
            }
            return formatter.format(CypherUtil.executeRemote(cypherQuery));
        }
    }

}
