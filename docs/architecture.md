# Architecture technique

```mermaid
flowchart LR
    client([Client Web / Mobile]) --> web[bank-web React]
    web -->|HTTP JSON| gateway[gateway-service<br/>Spring Cloud Gateway :8080]
    gateway --> ben[beneficiary-service :8081<br/>Command + Query + MCP Server]
    gateway --> tra[transfer-service :8082<br/>Command + Query + MCP Server]
    gateway --> bot[chat-bot-service :8083<br/>Spring AI + MCP Client]
    ben <-->|commands / events| axon[(Axon Server<br/>Event Store + Broker :8124)]
    tra <-->|commands / events| axon
    ben --- h2a[(H2 beneficiary-db)]
    tra --- h2b[(H2 transfer-db)]
    bot -->|MCP SSE| ben
    bot -->|MCP SSE| tra
    bot --> llm[[LLM OpenAI]]
    gateway -.-> discovery[discovery-service<br/>Eureka :8761]
    ben -.-> discovery
    tra -.-> discovery
    bot -.-> discovery
    gateway -.-> config[config-service<br/>Config Server :8888]
    ben -.-> config
    tra -.-> config
    bot -.-> config
```
