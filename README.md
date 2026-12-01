![CodeSparks.png](docs/CodeSparks.png)

# CodeSparks

基于 LangChain4j + MCP 的代码仓库分析助手：给定 Git 仓库地址，自动克隆仓库、读取源码并生成分析问题（默认 5 个）。

技术栈：Java 21、Spring Boot 4.1、LangChain4j 1.17、DeepSeek、JGit、MCP filesystem server。

## 运行

1. 环境：JDK 21、Maven、Node（`npx` 用于启动 MCP server）。
2. 配置密钥：`export DEEPSEEK_API_KEY=sk-你的key`（IDEA 在 Environment variables 中配置）。
3. 启动：`mvn spring-boot:run`

## 调用

```bash
curl -X POST http://localhost:8080/api/analyze \
  -H "Content-Type: application/json" \
  -d '{"repositoryUrl":"https://github.com/octocat/Hello-World","numberOfQuestions":5}'
```
