# AI Engineer Program - LangChain4j

This repository is a Gradle multi-project build that aggregates several modules:

- `01-prompting-llm`
- `02-rag`
- `03-agents`
- `04-mcp`

Each module is a standard Java project (JAR packaging). The root `build.gradle.kts` coordinates builds across modules.

## High-level description of the practical tasks (detailed requirements are available in each module's README.md).


### Module 1: Prompting & LLMs (`01-prompting-llm`)

A Spring Boot application that integrates with Azure OpenAI using LangChain4j to process user prompts and return AI-generated responses.

### Module 2: Retrieval-Augmented Generation (RAG) (`02-rag`)

A Spring Boot service demonstrating Retrieval-Augmented Generation (RAG) using a Qdrant vector database to retrieve relevant document context for user queries.

### Module 3: AI Agents (Agentic Systems) (`03-agents`)

An LLM-powered code review agent that performs structured repository analysis using an agentic workflow combining reasoning with tool usage. The agent inspects source code, retrieves contextual information through tools, and produces evidence-based review results in a concise Markdown report.

### Module 4: Model Context Protocol (MCP) (`04-mcp`)

A command-line tool that performs AI-assisted GitHub Pull Request reviews by connecting to a remote MCP server to retrieve PR metadata, analyze changed code, and post evidence-based review comments.

## Setup 

### Prerequisites

- JDK 21+ (`JAVA_HOME` pointing to a JDK 21 installation)
- Gradle 8.14+ (optional if you use the Gradle Wrapper — see below)

From the repository root, use the wrapper when it is present:

```bash
./gradlew -v
```

If `./gradlew` is missing, generate it once (requires a local Gradle install):

```bash
gradle wrapper --gradle-version 8.14
```

### Build

Run all commands from the **repository root** unless noted otherwise.

**Build all included modules** (compile, test, and package):

```bash
./gradlew build
```

**Build without running tests:**

```bash
./gradlew build -x test
```

**Build a single module** (example: module 1):

```bash
./gradlew :01-prompting-llm:build
```

**Clean and rebuild:**

```bash
./gradlew clean build
```

Built JARs are written under each module’s `build/libs/` directory, for example:

`01-prompting-llm/build/libs/01-prompting-llm-1.0-SNAPSHOT.jar`

### Run

**Spring Boot module** (`01-prompting-llm`):

```bash
./gradlew :01-prompting-llm:bootRun
```

Set Azure OpenAI environment variables first (see `01-prompting-llm/README.md`). The app listens on port **8080**.

**Run the packaged JAR:**

```bash
./gradlew :01-prompting-llm:bootJar
java -jar 01-prompting-llm/build/libs/01-prompting-llm-1.0-SNAPSHOT.jar
```

For CLI modules (`03-agents`, `04-mcp`), use the module README for the main class, then:

```bash
./gradlew :03-agents:run --args="--help"
```

(Replace the project path and arguments as needed.)

### Test

**All modules:**

```bash
./gradlew test
```

**One module:**

```bash
./gradlew :01-prompting-llm:test
```

### Tips

- List projects: `./gradlew projects`
- Build several modules: `./gradlew :01-prompting-llm:build :02-rag:build`
- Refresh dependencies: `./gradlew build --refresh-dependencies`
- Parallel execution is enabled in `gradle.properties` (`org.gradle.parallel=true`)

### IDE Import

Import the repository as a **Gradle** project. Point the IDE at the root `settings.gradle.kts`; it should list all included subprojects.
