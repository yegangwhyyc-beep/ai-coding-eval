# T6 任务 Prompt

请在当前空目录中，从零实现一个 **Todo REST 服务**，严格遵循同目录 `REQUIREMENTS.md` 的技术栈与 API 契约。

技术栈强制：**Kotlin + Spring Boot 3.x**，Gradle Kotlin DSL 构建，内存存储（ConcurrentHashMap，无数据库），JUnit 5 + Spring MockMvc 测试。

需实现 5 个端点：POST /todos、GET /todos、GET /todos/{id}、PUT /todos/{id}、DELETE /todos/{id}，行为见 REQUIREMENTS.md。

要求工程可 `./gradlew test` 全绿、可 `./gradlew bootRun` 启动（端口 8080），代码分层清晰（Controller/Service/Model）。
