package com.example.multiagent;

import org.json.JSONObject;
import org.json.JSONArray;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class LLMRouter {

    private final String apiKey;

    public LLMRouter(String apiKey) {
        this.apiKey = apiKey;
    }

    public List<String> route(
            String question,
            List<AssistantMeta> assistants
    ) throws Exception {

        String catalog = buildCatalog(assistants);
        String prompt = buildRouterPrompt(question, catalog);

        String response = callLLM(prompt);

        return parseAssistantIds(response);
    }

    private String buildCatalog(List<AssistantMeta> assistants) {

        StringBuilder sb = new StringBuilder();

        for (AssistantMeta a : assistants) {
            sb.append("Assistant ID: ").append(a.assistantId).append("\n");
            sb.append("Name: ").append(a.name).append("\n");
            sb.append("Description: ").append(a.description).append("\n");
            sb.append("----\n");
        }

        return sb.toString();
    }

    private String buildRouterPrompt(String question, String catalog) {

        return """
        你是一個專業的 AI 路由判斷引擎。

        你的任務是：
        根據「使用者問題」與「可用 Assistant 清單說明」，
        選出最適合回答該問題的 Assistant。

        判斷規則：
        1. 只允許回傳 ASSISTANT_ID
        2. 若有多個，使用英文逗號 , 分隔
        3. 若沒有適合的，回傳 NONE
        4. 嚴禁輸出任何解釋、說明、前後綴文字
        5. 僅允許輸出一行純 ASSISTANT_ID 結果

        使用者問題：
        """ + question + """

        可用 Assistant 清單：
        """ + catalog;
    }


    private String callLLM(String prompt) throws Exception {

        JSONObject body = new JSONObject();
        body.put("model", "gpt-4o-mini");
        body.put("input", prompt);
        body.put("stream", false);

        URL url = new URL("https://api.openai.com/v1/responses");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.toString().getBytes(StandardCharsets.UTF_8));
        }

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));

        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line);
        }

        JSONObject resp = new JSONObject(sb.toString());
        return resp.optString("output_text", "").trim();
    }

    private List<String> parseAssistantIds(String raw) {

        if (raw == null || raw.equalsIgnoreCase("NONE")) {
            return Collections.emptyList();
        }

        raw = raw.replace("，", ",");
        String[] parts = raw.split(",");

        List<String> result = new ArrayList<>();

        for (String p : parts) {
            String id = p.trim();
            if (!id.isEmpty()) {
                result.add(id);
            }
        }

        return result;
    }
}
