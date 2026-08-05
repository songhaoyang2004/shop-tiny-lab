# ShopTiny Lab

个人 Spring Boot 电商技术学习仓库（多模块脚手架）。

以轻量电商场景为载体，分模块练习主流 Java 后端技术栈：Spring Boot、MyBatis / MyBatis-Plus、Redis、Spring Security + JWT、Swagger、RabbitMQ、Elasticsearch、MongoDB、Docker 等。

> 学习过程中参考了开源电商教程项目的模块拆分思路，在此基础上完成了包名、模块命名、库表命名与文档的定制改造，形成独立的练习仓库。

## 技术栈

| 类别 | 技术 |
|------|------|
| 基础 | Java 8、Spring Boot 2.7、Maven 多模块 |
| 持久化 | MyBatis / MyBatis-Plus、MySQL、Druid、PageHelper |
| 安全 | Spring Security、JWT |
| 中间件 | Redis、RabbitMQ、Elasticsearch、MongoDB |
| 工程化 | Swagger、Lombok、Hutool、Docker、Jenkins |

## 模块一览

| 模块 | 说明 |
|------|------|
| `shop-tiny-boot` | Spring Boot + MyBatis 起步骨架 |
| `shop-tiny-01` ~ `08` | 架构篇递进：Swagger、Redis、Security、定时任务、ES、Mongo 等 |
| `shop-tiny` | 综合示例 |
| `shop-tiny-mybatis` / `generator` / `plus` | MyBatis 相关练习 |
| `shop-tiny-redis` / `rabbit` / `swagger` | 单项中间件整合 |
| `shop-tiny-docker` / `jenkins` | 容器化与 CI 部署练习 |
| `document/sql/shop_tiny.sql` | 示例库表脚本 |

## 快速开始

1. 安装并启动 MySQL（建议 JDK 8 / 17）
2. 创建数据库 `shop_tiny`，导入 `document/sql/shop_tiny.sql`
3. 修改目标模块 `application.yml` 中的数据库账号密码
4. 用 IDE 打开本仓库根目录（含父 `pom.xml`）
5. 运行例如 `shop-tiny-boot` 下的 `ShopTinyApplication`

```bash
# 仅编译某个模块（示例）
mvn -pl shop-tiny-boot -am package -DskipTests
```

## 学习路径建议

1. **骨架**：`shop-tiny-boot` → MyBatis / Generator  
2. **接口与缓存**：Swagger → Redis  
3. **安全**：Spring Security + JWT  
4. **中间件**：RabbitMQ / ES / MongoDB  
5. **部署**：Docker / Jenkins  

## 作者

Song Haoyang（hsong3）

## License

本仓库用于个人学习与作品展示。第三方依赖与开源组件遵循其各自许可证。
