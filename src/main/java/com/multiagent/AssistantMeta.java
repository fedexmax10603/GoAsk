package com.example.multiagent;

public class AssistantMeta {

    public String assistantId;
    public String name;
    public String model;
    public String description;
    public boolean sqlAgent;
    public boolean useVector;

    public AssistantMeta(
            String assistantId,
            String name,
            String model,
            String description,
            boolean sqlAgent,
            boolean useVector
    ) {
        this.assistantId = assistantId;
        this.name = name;
        this.model = model;
        this.description = description;
        this.sqlAgent = sqlAgent;
        this.useVector = useVector;
    }
}
