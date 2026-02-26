# Multi-Agent AI Orchestration Engine

A modular multi-agent orchestration framework built in Java.

This project demonstrates how to design a production-style LLM
orchestration system featuring:

-   LLM-based dynamic routing
-   Multi-agent execution
-   SQL Agent with whitelist protection
-   Model abstraction (OpenAI / Ollama ready)
-   LLM-based answer aggregation
-   Clean modular architecture

This is not a chatbot. It is an AI orchestration engine.

------------------------------------------------------------------------

## Architecture Overview

User Question ↓ LLM Router ↓ Selected Assistant(s) ↓ Executor Layer
(OpenAI / Ollama / SQL) ↓ LLM Merge Layer ↓ Final Response

------------------------------------------------------------------------

## Project Structure

com/example/multiagent/

├── AssistantExecutor.java\
├── AssistantMeta.java\
├── MultiAgentEngine.java

├── cache/

├── executor/\
│ ├── OpenAIExecutor.java\
│ ├── OllamaExecutor.java\
│ └── SqlAgentExecutor.java

├── router/\
│ └── LLMRouter.java

├── sql/\
│ └── SqlSanitizer.java

├── stream/\
│ └── StreamingHandler.java

└── vector/\
└── VectorRetriever.java

------------------------------------------------------------------------

## Core Components

### MultiAgentEngine

Central orchestration controller. - Invokes LLMRouter - Executes
selected assistants - Aggregates results via LLM merge layer

### LLMRouter

LLM-driven routing mechanism. - Converts assistant list into structured
catalog - Calls OpenAI Responses API - Strictly enforces ASSISTANT_ID
output

### Executor Layer

OpenAIExecutor\
OllamaExecutor\
SqlAgentExecutor

### SqlSanitizer

Security layer for SQL Agent with whitelist enforcement.

### StreamingHandler

Optional streaming support layer.

### VectorRetriever

Optional RAG integration interface.

------------------------------------------------------------------------

## Example Usage

AssistantMeta sqlAgent = new AssistantMeta( "demo_sql", "SQL Assistant",
"gpt-4o-mini", "Handles database-related queries", true, false );

MultiAgentEngine engine = new MultiAgentEngine(openaiKey, ollamaUrl);

String result = engine.runALLagent( "How many users registered last
month?", assistantList );

------------------------------------------------------------------------

## Requirements

-   Java 17+
-   org.json
-   OpenAI API key
-   Optional: Ollama server

------------------------------------------------------------------------

## License

MIT License