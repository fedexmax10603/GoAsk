package com.example.multiagent.executor;

import com.example.multiagent.*;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

public class OpenAIExecutor implements AssistantExecutor {

    private final String apiKey;

    public OpenAIExecutor(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String execute(String question, AssistantMeta meta) throws Exception {
        return callOpenAI(meta.model, question);
    }

    public String executeText(String prompt) throws Exception {
        return callOpenAI("gpt-4o-mini", prompt);
    }

    private String callOpenAI(String model, String input) throws Exception {

        JSONObject body = new JSONObject();
        body.put("model", model);
        body.put("input", input);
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

        return resp.optString("output_text", "");
    }
}
