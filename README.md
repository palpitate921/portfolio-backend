# 个人作品集网站 · 后端

为个人作品集网站提供内容存储、后台管理与公开访问接口。前台页面无需登录即可读取内容，后台接口通过 Bearer Token 鉴权。

## 技术栈

- Spring Boot 4.2.0
- Java 25
- Spring Data JPA / Hibernate
- Spring Security
- PostgreSQL
- Maven

## 主要功能

- **公开接口**：个人信息、作品、技能、经历，另提供一次性聚合接口
- **后台接口**：作品 / 技能 / 经历增删改查，个人信息与头像维护，管理员账号名与密码修改
- **图片存储**：作品多图上传，图片以 UUID 文件名存入本地 `uploads/` 目录，通过 `/uploads/**` 静态映射访问
- **工程实践**：统一响应结构 `Result{code, message, data}`、全局异常处理、CORS 配置、Token 鉴权过滤器

## 目录结构

```
src/main/java/com/example/dpm/
├── common/        # 统一响应、业务异常、全局异常处理
├── config/        # 安全、鉴权过滤器、CORS、静态资源映射
├── controller/    # 公开接口、后台接口、登录、上传
├── dto/           # 登录请求与响应
├── entity/        # SysUser / Profile / Project / Skill / Experience / ProjectImage
├── repository/    # Spring Data JPA 数据访问层
└── service/       # 业务逻辑
src/main/resources/db/   # 数据库建表与初始数据脚本
```

## 本地运行

**1. 准备数据库**

安装 PostgreSQL，创建数据库 `dpm`，然后依次执行 `src/main/resources/db/` 下的脚本：

```
schema.sql  →  schema-extra.sql  →  schema-extra2.sql
```

`data.sql` 是初始示例数据，可选执行。

**2. 配置数据库密码**

在 `src/main/resources/` 下新建文件 `application-local.properties`，内容如下：

```properties
spring.datasource.password=你的本地数据库密码
```

主配置中已设置 `spring.profiles.active=local`，启动时会加载该文件。**该文件已被 `.gitignore` 忽略，不会提交到仓库**。真实密码不写入 `application.properties`，部署时也可用环境变量 `DB_PASSWORD` 覆盖。

**3. 启动服务**

```bash
mvn spring-boot:run
```

也可以直接在 IDEA 中运行 `DpmApplication`。服务启动后监听 `18081` 端口。

**4. 验证**

```bash
curl http://localhost:18081/api/portfolio/all
```

返回 `code: 200` 即表示服务与数据库连通正常。

## 接口一览

| 路径 | 说明 | 鉴权 |
| --- | --- | --- |
| `/api/portfolio/all` | 首页所需的全部数据 | 否 |
| `/api/portfolio/profile` | 个人信息 | 否 |
| `/api/portfolio/projects` | 作品列表 | 否 |
| `/api/portfolio/skills` | 技能列表 | 否 |
| `/api/portfolio/experiences` | 经历列表 | 否 |
| `/api/auth/login` | 登录，返回 Token | 否 |
| `/api/admin/**` | 后台内容管理 | Bearer Token |
| `/api/admin/upload` | 通用图片上传 | Bearer Token |
| `/uploads/**` | 已上传图片静态访问 | 否 |

## 说明

- 上传目录默认为进程工作目录下的 `uploads/`，单文件上限 10MB。
- Token 为内存实现，服务重启后需重新登录；如需多实例部署可替换为 JWT。
- 对应的前端仓库：`portfolio-frontend`。

<!--
## 界面截图

将截图放到 docs/ 目录后，取消下面的注释即可展示：

![后台仪表盘](docs/admin-dashboard.png)
-->
