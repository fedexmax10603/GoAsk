package com.example.multiagent.executor;

import com.example.multiagent.*;
import org.json.JSONObject;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class OllamaExecutor implements AssistantExecutor {

    private final String baseUrl;

    public OllamaExecutor(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    @Override
    public String execute(String question, AssistantMeta meta) throws Exception {

        JSONObject body = new JSONObject();
        body.put("model", meta.model);
        body.put("stream", false);

        JSONObject msg = new JSONObject();
        msg.put("role", "user");
        msg.put("content", question);

        body.put("messages", new org.json.JSONArray().put(msg));

        URL url = new URL(baseUrl + "/api/chat");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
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
        return resp.getJSONObject("message").getString("content");
    }
}
