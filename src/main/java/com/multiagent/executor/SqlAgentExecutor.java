package com.example.multiagent.executor;

import com.example.multiagent.*;
import com.example.multiagent.sql.SqlSanitizer;

public class SqlAgentExecutor implements AssistantExecutor {

    private final SqlSanitizer sanitizer;

    public SqlAgentExecutor(SqlSanitizer sanitizer) {
        this.sanitizer = sanitizer;
    }

    @Override
    public String execute(String question, AssistantMeta meta) {

        String generatedSql = "SELECT id, name FROM users;";

        String safeSql = sanitizer.sanitize(meta.assistantId, generatedSql);

        return "Generated SQL:\n" + safeSql;
    }
}
