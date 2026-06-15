# AI Application Generation Platform

AI Application Generation Platform 是一个前后端分离的 AI 应用生成系统。用户可以输入需求描述，由后端调用大模型生成 HTML 或 Vue 项目代码，并支持在线预览、可视化编辑、部署、截图封面、应用管理和后台管理。

## 核心功能

- 用户注册、登录、会话管理和权限校验
- 通过 AI 对话生成 HTML 单页应用或 Vue 项目
- 生成过程流式输出，前端实时展示生成进度
- 生成应用在线预览、编辑、部署和源码下载
- 应用封面截图并上传到对象存储
- 应用、对话历史、用户等后台管理能力
- Redis 会话存储、对话记忆和分布式限流
- 基于 LangChain4j / LangGraph4j 的 AI 工作流和工具调用

## 技术栈

后端：

- Java 21
- Spring Boot 3.5.x
- MyBatis-Flex
- MySQL
- Redis / Redisson / Spring Session
- LangChain4j
- LangGraph4j
- 腾讯云 COS
- Selenium / ChromeDriver
- Knife4j / Springdoc OpenAPI

前端：

- Vue 3
- TypeScript
- Vite
- Pinia
- Vue Router
- Ant Design Vue
- Axios
- Markdown-It / Highlight.js

## 项目结构

```text
.
├── sql/                                # 数据库初始化脚本
├── src/main/java/com/yupi/yuaicodemother
│   ├── ai/                             # AI 服务、模型、工具和安全护栏
│   ├── config/                         # Spring、Redis、COS、AI 模型配置
│   ├── controller/                     # HTTP API
│   ├── core/                           # 代码生成、解析、保存、构建核心逻辑
│   ├── langgraph4j/                    # AI 工作流节点、状态和工具
│   ├── manager/                        # 对象存储等外部资源管理
│   ├── model/                          # DTO、VO、实体和枚举
│   ├── ratelimter/                     # 分布式限流
│   ├── service/                        # 业务服务
│   └── utils/                          # 工具类
├── src/main/resources
│   ├── application.yml                 # 公共配置模板，已脱敏
│   ├── application-local.example.yml   # 本地配置示例
│   ├── mapper/                         # MyBatis-Flex XML
│   ├── prompt/                         # AI 系统提示词
│   └── drivers/                        # ChromeDriver
└── yu-ai-code-mother-frontend/         # Vue 前端项目
```

## 启动前必须修改的配置

公开仓库中的配置均已脱敏。启动前请先复制本地配置模板：

```bash
cp src/main/resources/application-local.example.yml src/main/resources/application-local.yml
```

然后按实际环境修改：

- `spring.datasource.url`：MySQL 地址、端口和库名，建议写在本地 `application-local.yml`
- `spring.datasource.username`：数据库用户名
- `spring.datasource.password`：数据库密码
- `spring.data.redis.host`：Redis 地址
- `spring.data.redis.password`：Redis 密码，没有密码时留空
- `langchain4j.open-ai.*.api-key`：大模型 API 密钥
- `langchain4j.open-ai.*.base-url`：大模型服务地址
- `cos.client.*`：对象存储域名、SecretId、SecretKey、地域和桶名
- `pexels.api-key`：Pexels 图片搜索 API 密钥
- `dashscope.api-key`：DashScope API 密钥
- `code.deploy-host`：部署后应用的公网访问地址

前端环境文件可由示例文件复制得到：

```bash
cp yu-ai-code-mother-frontend/.env.development.example yu-ai-code-mother-frontend/.env.development
cp yu-ai-code-mother-frontend/.env.production.example yu-ai-code-mother-frontend/.env.production
```

- `VITE_API_BASE_URL`：后端接口基础路径，开发环境通常为 `/api`
- `VITE_DEPLOY_DOMAIN`：生成应用的访问域名

## 数据库初始化

1. 创建 MySQL 数据库并执行初始化脚本：

```bash
mysql -u <在这里填入你的数据库用户名> -p < sql/create_table.sql
```

2. 确认 `application.yml` 或 `application-local.yml` 中的数据库连接信息与实际环境一致。

3. 项目不会提交真实业务数据。请勿把含有客户、供应商、员工、手机号、邮箱、地址、登录日志、操作日志等信息的 SQL dump 上传到仓库。

## 后端启动

确保本机已安装 Java 21、MySQL 和 Redis。

```bash
./mvnw clean package -DskipTests
./mvnw spring-boot:run
```

Windows PowerShell 可使用：

```powershell
.\mvnw.cmd spring-boot:run
```

默认后端地址：

- API：`http://localhost:8123/api`
- Knife4j：`http://localhost:8123/api/doc.html`

## 前端启动

```bash
cd yu-ai-code-mother-frontend
npm install
npm run dev
```

默认前端开发地址由 Vite 输出，通常是 `http://localhost:5173`。开发环境下 `/api` 会通过 `vite.config.ts` 代理到 `http://localhost:8123`。

## 完整运行步骤

1. 安装 Java 21、Node.js、MySQL、Redis。
2. 执行 `sql/create_table.sql` 初始化数据库。
3. 复制 `src/main/resources/application-local.example.yml` 为 `application-local.yml`。
4. 复制前端 `.env.*.example` 文件为实际 `.env.*` 文件。
5. 填写数据库、Redis、大模型、对象存储、Pexels、DashScope 等配置。
6. 启动后端：`./mvnw spring-boot:run`。
7. 启动前端：进入 `yu-ai-code-mother-frontend` 后执行 `npm install && npm run dev`。
8. 打开前端页面，注册用户并开始创建应用。

## 常见问题

`application-local.yml` 没有生效：

检查 `spring.profiles.active` 是否为 `local`，并确认文件位于 `src/main/resources/application-local.yml`。

后端启动时报数据库连接失败：

确认 MySQL 已启动、数据库已创建、账号密码正确，并检查 JDBC URL 中的主机、端口和库名。

Redis 连接失败：

确认 Redis 已启动。如果 Redis 没有设置密码，请将 `spring.data.redis.password` 留空。

AI 生成失败：

检查大模型 `api-key`、`base-url`、模型名称和账户额度。不同供应商的兼容模式路径可能不同。

截图或部署封面失败：

确认 ChromeDriver 可用，且 `cos.client.*` 配置正确。对象存储桶需要允许应用上传，并确保访问域名可公开读取或已按业务需求授权。

前端请求 404 或跨域：

开发环境优先检查 `yu-ai-code-mother-frontend/vite.config.ts` 中 `/api` 代理目标是否指向后端 `http://localhost:8123`。

## 上传 GitHub 前的安全提醒

- 不要提交 `src/main/resources/application-local.yml`、`.env`、IDE 配置、日志、构建产物、临时文件和数据库 dump。
- 提交前扫描 API key、token、secret、password、数据库连接、Redis 密码、服务器 IP、私钥、access key。
- SQL 文件只保留建表语句和必要的匿名示例数据，不上传真实手机号、邮箱、地址、客户、供应商、员工、登录日志或操作日志。
- 如果密钥曾经出现在 Git 历史中，请立即在对应平台吊销并重新生成。删除 Git 历史不能让已经泄露的密钥恢复安全。
- 对外发布时建议使用 orphan 分支或新仓库，只上传当前脱敏后的单次初始提交。
