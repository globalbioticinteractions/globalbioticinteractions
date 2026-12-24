package org.eol.globi.util;

import org.hamcrest.core.Is;
import org.junit.Test;

import java.util.TreeMap;

import static org.hamcrest.MatcherAssert.assertThat;

public class CypherQueryTest {

    @Test
    public void createQueryWithLimit() {
        CypherQuery cypherQuery = new CypherQuery("SOME QUERY", new TreeMap<>(), "5", 0L, 15L);
        assertThat("CYPHER 5 SOME QUERY SKIP 0 LIMIT 15",
                Is.is(cypherQuery.renderVersionedQuery()));
    }

}