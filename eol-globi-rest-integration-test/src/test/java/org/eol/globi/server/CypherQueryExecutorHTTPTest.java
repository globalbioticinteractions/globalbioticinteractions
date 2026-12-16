package org.eol.globi.server;

import org.eol.globi.util.CypherQuery;
import org.junit.Test;

import java.io.IOException;
import java.util.TreeMap;

public class CypherQueryExecutorHTTPTest {

    @Test(expected = IOException.class)
    public void pagingQuery() throws IOException {
        CypherQueryExecutorHTTP executor = new CypherQueryExecutorHTTP(
                new CypherQuery(
                        "MATCH (t:Taxon) RETURN t",
                        new TreeMap<>(),
                        "5.0",
                        40000L,
                        100L)
        );
        executor.execute(null);
    }

}