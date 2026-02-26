# 多代理 AI 協作引擎 (Multi-Agent AI Orchestration Engine)

本專案為一套模組化的多代理 AI 協作框架，使用 Java 開發。

本系統展示如何設計具備生產級架構的 LLM 協作引擎，包含：

-   LLM 動態路由機制
-   多代理執行架構
-   具白名單保護的 SQL Agent
-   模型抽象層（支援 OpenAI / Ollama）
-   LLM 統整答案機制
-   清晰模組化架構設計

本專案不是單純聊天機器人。 它是一個 AI 協作引擎架構。

------------------------------------------------------------------------

## 架構流程

使用者問題\
↓\
LLM 路由判斷\
↓\
選定 Assistant\
↓\
執行層（OpenAI / Ollama / SQL）\
↓\
LLM 統整層\
↓\
最終回覆

------------------------------------------------------------------------

## 專案目錄結構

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

## 核心模組說明

### MultiAgentEngine

系統核心協調控制器： - 呼叫 LLMRouter 進行路由判斷 - 執行被選中的
Assistant - 透過 LLM 進行答案統整

### LLMRouter

LLM 驅動的路由機制： - 將 Assistant 清單轉為結構化目錄 - 呼叫 OpenAI
Responses API - 強制僅回傳 ASSISTANT_ID

### Executor 執行層

包含： - OpenAIExecutor - OllamaExecutor - SqlAgentExecutor

### SqlSanitizer

SQL Agent 安全層： - 白名單驗證 - 防止非法資料表或欄位存取

### StreamingHandler

可選串流處理層，支援未來 SSE 或 WebSocket 擴充。

### VectorRetriever

可選向量檢索介面，可整合 Qdrant 等向量資料庫。

------------------------------------------------------------------------

## 使用範例

AssistantMeta sqlAgent = new AssistantMeta( "demo_sql", "SQL 助理",
"gpt-4o-mini", "處理資料庫相關問題", true, false );

MultiAgentEngine engine = new MultiAgentEngine(openaiKey, ollamaUrl);

String result = engine.runALLagent( "上個月新增了多少使用者？",
assistantList );

------------------------------------------------------------------------

## 系統需求

-   Java 17 以上版本
-   org.json 函式庫
-   OpenAI API Key
-   （選用）Ollama 本地模型服務

------------------------------------------------------------------------

## 設計理念

本專案著重於：

-   模組化 AI 系統設計
-   清晰職責分離
-   安全的 SQL Agent 整合
-   使用 LLM 作為路由核心，而非關鍵字規則
-   可擴展的生產級架構

目標在於展示可擴展的 AI 系統架構設計，而非單一聊天應用。

------------------------------------------------------------------------

## 授權

MIT License
