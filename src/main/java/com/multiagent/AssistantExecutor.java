package com.example.multiagent;

public interface AssistantExecutor {

    String execute(
            String question,
            AssistantMeta meta
    ) throws Exception;
}
