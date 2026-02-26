package com.example.multiagent;

import java.util.*;
import com.example.multiagent.executor.*;
import com.example.multiagent.sql.SqlSanitizer;

public class MultiAgentEngine {

    private final Map<String, AssistantExecutor> executors = new HashMap<>();
    private final LLMRouter router;
    private final OpenAIExecutor openAIExecutor;

    public MultiAgentEngine(String openaiKey, String ollamaUrl) {

        this.router = new LLMRouter(openaiKey);

        this.openAIExecutor = new OpenAIExecutor(openaiKey);

        executors.put("openai", openAIExecutor);
        executors.put("ollama", new OllamaExecutor(ollamaUrl));
        executors.put("sql", new SqlAgentExecutor(new SqlSanitizer()));
    }

    public String runALLagent(
            String question,
            List<AssistantMeta> assistants
    ) throws Exception {

        // 1) Router 選擇 assistant ids
        List<String> selectedIds = router.route(question, assistants);

        if (selectedIds == null || selectedIds.isEmpty()) {
            return "NONE";
        }

        // 2) 執行選中的 assistants
        Map<String, String> answers = new LinkedHashMap<>();

        for (AssistantMeta meta : assistants) {

            if (!selectedIds.contains(meta.assistantId)) {
                continue;
            }

            AssistantExecutor executor = pickExecutor(meta);

            String ans = executor.execute(question, meta);

            answers.put(meta.name, ans);
        }

        // 3) 合併答案（LLM）
        return mergeAnswersByLLM(question, answers);
    }

    private AssistantExecutor pickExecutor(AssistantMeta meta) {

        if (meta.sqlAgent) {
            return executors.get("sql");
        }
        return executors.get("openai");
    }

    private String mergeAnswersByLLM(
            String question,
            Map<String, String> answers
    ) throws Exception {

        StringBuilder prompt = new StringBuilder();

        prompt.append("請將以下多個回答整理成一個最終答案。\n");
        prompt.append("規則：\n");
        prompt.append("1. 使用條列式並換行\n");
        prompt.append("2. 必要時加小標題\n");
        prompt.append("3. 不要提到任何機器人名稱或來源\n");
        prompt.append("4. 使用繁體中文\n\n");
        prompt.append("使用者問題：\n").append(question).append("\n\n");

        for (Map.Entry<String, String> e : answers.entrySet()) {
            prompt.append("參考內容：\n");
            prompt.append(e.getValue()).append("\n\n");
        }


        return openAIExecutor.executeText(prompt.toString());
    }
}
