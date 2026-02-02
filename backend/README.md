# todo-backend (Kotlin + Spring Boot)

这个目录只负责“后端框架 + 依赖 + 可启动骨架”。业务代码你可以自己写/改。

## 已包含的能力
- Kotlin + Spring Boot 3
- REST API（路径前缀 `/api`）
- JPA + H2（默认内存库）
- Actuator（`/actuator/health`）
- OpenAPI / Swagger UI（`/swagger-ui.html`）
- `test` profile 下的测试辅助接口（`/api/test/reset`）

## 本地启动（需要先生成 Gradle Wrapper）
如果你机器上已经有 Gradle，可以在 `backend/` 下执行：

```zsh
gradle wrapper
```

然后就可以用：

```zsh
./gradlew bootRun
```

以测试配置启动（给 Cypress 用）：

```zsh
./gradlew bootRun --args='--spring.profiles.active=test'
```

## 运行后端测试
```zsh
./gradlew test
```

> 如果你希望我把 Gradle Wrapper 文件也加进来（`gradlew`, `gradlew.bat`, `gradle/wrapper/*`），我也可以直接生成。现在先保持最小化，避免你还没决定 Java/Gradle 版本。
