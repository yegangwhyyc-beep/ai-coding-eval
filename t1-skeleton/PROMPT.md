# T1 任务 Prompt

请在本 Java 项目中实现 `com.eval.util.RateLimiter` 类（文件已存在，当前是未实现的骨架）。

要求实现一个**令牌桶（token bucket）限流器**，满足以下契约：

- 构造函数：`RateLimiter(int capacity, int refillTokens, long refillPeriodMillis)`
- 方法：`boolean tryAcquire()` —— 若有可用令牌则消费 1 个并返回 true，否则返回 false
- 令牌桶初始为**满**（capacity 个令牌）
- 每经过 `refillPeriodMillis` 毫秒，补充 `refillTokens` 个令牌，但总量不得超过 `capacity`
- 必须**线程安全**

实现完成后确保项目可通过 `./gradlew test` 编译。不要修改测试目录，不要新增外部依赖。
