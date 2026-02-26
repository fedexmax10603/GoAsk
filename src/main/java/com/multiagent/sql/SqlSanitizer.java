package com.example.multiagent.sql;

import java.util.*;

public class SqlSanitizer {

    private final Map<String, Set<String>> whitelist = new HashMap<>();

    public SqlSanitizer() {
        whitelist.put("demo_sql", Set.of("users", "orders"));
    }

    public String sanitize(String assistantId, String sql) {

        for (String table : whitelist.getOrDefault(assistantId, Set.of())) {
            if (sql.toLowerCase().contains(table)) {
                return sql;
            }
        }

        return "-- SQL rejected by whitelist";
    }
}
