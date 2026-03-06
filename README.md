# 🤖 Agentic CLI Orchestration with Tools4AI

This project provides a technical demonstration of **CLI-based tool calling** for autonomous agents using the [Tools4AI](https://github.com/vishalmysore/Tools4AI) framework. It explores the architectural patterns of mapping natural language to local executable scripts, providing a lightweight alternative and complement to standardized protocols like the Model Context Protocol (MCP).

## 🧩 The "Skill as a Binary" Pattern

In an agentic system, a **Skill** is an interface between LLM reasoning and system execution. While modern trends lean toward specialized interface protocols, this project demonstrates the efficiency of utilizing the **Operating System as the Tool Layer**.

- **Agent Runtime**: (Java/Tools4AI) Manages the lifecycle, state, and tool registry.
- **Reasoning Engine**: (LLM) Performs intent classification and entity extraction.
- **Execution Layer**: Native binaries and shell scripts (`.cmd`, `.sh`, `.py`, etc.) that act as deterministic tools.

### Execution Workflow
1.  **Intent Parsing**: LLM receives a prompt and identifies the target script via metadata headers in `shell_actions.yaml`.
2.  **Entity Mapping**: The LLM maps unstructured text into defined script parameters.
3.  **Process Invocation**: The agent spawns a native process, passing extracted entities as command-line arguments.
4.  **Feedback Loop**: Script exit codes and `stdout` provide the "Observation" for the agent's next "Thought" cycle.

---

## 🏗️ Technical Architecture

```mermaid
graph TD
    User([User Prompt]) --> Agent[Tools4AI Agent Runtime]
    Agent -->|Prompt + Tool Schemas| LLM[LLM Reasoning Engine]
    LLM -->|Selected Action + Arguments| Agent
    Agent -->|Exec Process| CLI[Native CLI Tools]
    CLI -->|Stdout / Exit Code| Agent
    Agent -->|Contextual Response| User
```

---

## ⚖️ Architectural Trade-offs: CLI vs. MCP

The Model Context Protocol (MCP) and CLI-based tool calling address similar goals through different abstractions. Understanding when to use each is critical for systems architecture.

### CLI-Based Execution (Direct Path)
*   **Decoupled Polyglotism**: Scripts can be written in any language (Python, Bash, Go) without needing a server wrapper.
*   **Low Latency**: No network or IPC overhead; scripts are invoked as direct children of the agent process.
*   **Legacy Integration**: Ideal for wrapping existing enterprise scripts that were never intended to be "services."
*   **Complexity**: Metadata must be manually maintained in a registry (like the YAML used here).

### MCP (Protocolized Path)
*   **Standardized Discovery**: Dynamic tool negotiation between independent services.
*   **Distributed Architecture**: Tools can live on separate servers or containers.
*   **Resource Management**: Better suited for long-running tool services that maintain internal state.
*   **Overhead**: Requires implementing specific transport layers (STDIO/HTTP) and handling protocol-level handshakes.

| Criterion | CLI Execution | MCP Implementation |
| :--- | :--- | :--- |
| **Interface** | Executable / CLI Args | JSON-RPC over STDIO/HTTP |
| **State** | Stateless / Ephemeral | State-aware Services |
| **Discovery** | Static (Config-based) | Dynamic (Handshake-based) |
| **Setup** | Low (Zero Boilerplate) | Moderate (Server Implementation) |

---

## 🛠️ Project Implementation

- **Registry (`src/main/resources/shell_actions.yaml`)**: Defines the "Contract" for each CLI skill (Schema, Parameters, Descriptions).
- **Toolbox (`cli/`)**: Contains the implementation (`.cmd` scripts) representing the agent's capabilities.
- **Runtime (`CliAgentDemo.java`)**: Implements the `OpenAiActionProcessor` to drive the NLP-to-Binary bridge.

## 🚦 Usage

1.  **Configuration**: Set your model provider and base URL in `src/main/resources/tools4ai.properties`.
2.  **Build & Run**:
    ```bash
    mvn clean compile exec:java
    ```

## 🔍 Examples for Technical Validation

- *"Add a new lead John Smith from Acme Corp"* (Tests multi-parameter extraction)
- *"Generate summary report for Q1"* (Tests contextual matching)
- *"Show overdue invoices"* (Tests zero-parameter script invocation)

---

> [!NOTE]
> This demo highlights that the choice between CLI and MCP isn't binary. A mature agent architecture may use CLI for fast, local script orchestration while utilizing MCP for connecting to complex, remote data sources.
