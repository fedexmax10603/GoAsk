package com.example.multiagent.stream;

public class StreamingHandler {

    public void send(String token) {
        System.out.print(token);
    }

    public void done() {
        System.out.println("\n[DONE]");
    }
}
