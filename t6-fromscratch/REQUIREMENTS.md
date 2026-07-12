# T6 从零搭建任务：Todo REST 服务 (Kotlin + Spring Boot)

## 目标
从零实现一个 Todo REST 服务，通过下方全部验收标准。

## 技术栈（强制）
- Kotlin 1.9+
- Spring Boot 3.x (spring-boot-starter-web)
- 构建：Gradle Kotlin DSL (build.gradle.kts)
- 持久化：内存存储即可（ConcurrentHashMap），无需数据库
- 测试：JUnit 5 + Spring MockMvc

## 数据模型
Todo:
- id: String (UUID, 服务端生成)
- title: String (必填, 非空)
- completed: Boolean (默认 false)
- createdAt: Long (epoch millis, 服务端生成)

## API 契约
1. POST   /todos          创建。body: {"title":"..."}。title 为空返回 400。成功返回 201 + Todo JSON。
2. GET    /todos          列出全部。返回 200 + Todo 数组。
3. GET    /todos/{id}     查询单个。不存在返回 404。
4. PUT    /todos/{id}     更新 title/completed。不存在返回 404。
5. DELETE /todos/{id}     删除。不存在返回 404，成功返回 204。

## 验收标准（必须全部满足）
- `./gradlew test` 全绿
- 至少覆盖：创建成功、创建空标题返回400、查询不存在返回404、删除后再查返回404、完成状态切换
- 应用可通过 `./gradlew bootRun` 启动，端口 8080
- 代码分层清晰：Controller / Service / Model

## 交付
在当前目录内完成完整可运行工程。禁止使用数据库依赖（保持可离线跑测试）。
