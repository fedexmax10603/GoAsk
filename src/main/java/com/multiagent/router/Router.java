package com.example.multiagent;

import java.util.*;

public class Router {

    public List<AssistantMeta> route(
            String question,
            List<AssistantMeta> assistants
    ) {

        List<AssistantMeta> result = new ArrayList<>();

        for (AssistantMeta meta : assistants) {

            if (question.toLowerCase().contains("sql")
                    && meta.sqlAgent) {
                result.add(meta);
                continue;
            }

            if (!meta.sqlAgent) {
                result.add(meta);
            }
        }

        return result;
    }
}
