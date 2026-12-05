# TACZ Genuine Overhaul — TACZ 真实化大修核心模组

> 为 Minecraft TACZ 提供 真实的机制  

## 项目定位

- **自研核心伤害管线**，不依赖任何闭源核心模组作为运行前置。
- 所有数值、映射、倍率、伤情规则均由 `config/taczGenuineOverhaul` 驱动，用户无需改代码。
- 附带一套自定义枪包，示范如何把数据接入核心规则。

## 版本基线

| 项目        | 版本     |
| --------- | ------ |
| Minecraft | 1.20.1 |
| 加载器       | Forge  |
| TACZ      | 1.2.0  |

## 文档索引

### 开发者文档（`docs/`）

| 文档                                              | 内容                         |
| ----------------------------------------------- | -------------------------- |
| [01-BASELINE.md](docs/01-BASELINE.md)           | 版本锚定、许可证、依赖决策、“不做”清单       |
| [02-REFERENCES.md](docs/02-REFERENCES.md)       | 参考模组链接、可复用点、依赖/参考判定        |
| [03-ARCHITECTURE.md](docs/03-ARCHITECTURE.md)   | 伤害管线设计、事件入口、工程包结构          |
| [04-CONFIG-SYSTEM.md](docs/04-CONFIG-SYSTEM.md) | 配置分层、字段定义、加载器、热重载、校验       |
| [05-GUNPACK.md](docs/05-GUNPACK.md)             | 自定义枪包规范、命名空间、接入流程          |
| [06-TESTING.md](docs/06-TESTING.md)             | 单元测试、游戏内矩阵、兼容性、性能          |
| [07-RELEASE.md](docs/07-RELEASE.md)             | README/CHANGELOG 要求、发布检查清单 |
| [08-RISKS-TODO.md](docs/08-RISKS-TODO.md)       | 风险与回退方案、可执行 TODO 清单        |

### 用户文档（`docs/user/`）

| 文档                                                 | 内容              |
| -------------------------------------------------- | --------------- |
| [CONFIG-COOKBOOK.md](docs/user/CONFIG-COOKBOOK.md) | 配置字段速查 + 常见改法配方 |
| [GUNPACK-GUIDE.md](docs/user/GUNPACK-GUIDE.md)     | 从零添加一把枪、接入核心规则  |

## 快速开始（开发者）

```bash
git clone https://github.com/Nocturne-chris/TACZ-Genuine-Overhaul.git
cd TACZ-Genuine-Overhaul
./gradlew build
```
