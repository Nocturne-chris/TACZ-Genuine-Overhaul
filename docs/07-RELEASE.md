# 07 · 文档与发布

## 1. 发布必须包含

- [ ] `README.md`：机制说明、配置字段表、枪包接入指南
- [ ] `CHANGELOG.md`：每次版本变更
- [ ] 默认 `config/tacz_genuine_overhaul/` 全套 JSON
- [ ] 《从零添加一把枪》教程（即 `docs/user/GUNPACK-GUIDE.md`）
- [ ] 《配置 Cookbook》（即 `docs/user/CONFIG-COOKBOOK.md`）

## 2. README 必须回答

1. 这个模组改变了什么？（部位 + 甲弹 + 伤情）
2. 我需要装什么前置？（TACZ 1.2.0）
3. 我第一次启动后该改哪个文件？
4. 改完怎么生效？（`/tacz-genuine-overhaul reload`）
5. 改坏了怎么恢复？（删 config 文件即恢复默认）

## 3. 发布前检查清单

- [ ] 许可证合规（若依赖 GPL 库则本项目 GPL 兼容）
- [ ] 不包含闭源模组代码/资源
- [ ] 不包含反编译产物
- [ ] 配置文件全部有默认值
- [ ] 崩溃日志无 TACZ 事件死循环
- [ ] 专用服务器可启动
- [ ] `/tacz-genuine-overhaul validate` 在默认配置下零警告

## 4. 版本号规范

`MAJOR.MINOR.PATCH`

- MAJOR：配置结构不兼容变更（需迁移）
- MINOR：新增配置字段/功能，向后兼容
- PATCH：修复、数值微调

## 5. 发布渠道

- GitHub Releases（源码 + jar + 默认 config）
- CurseForge / Modrinth（jar）
- 每次发布附带 `migration.log` 示例（如有迁移）