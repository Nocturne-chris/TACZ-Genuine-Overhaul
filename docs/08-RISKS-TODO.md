# 08 · 风险与回退 + 可执行 TODO

## 1. 风险与回退

| 风险 | 影响 | 回退方案                                           |
| ------------------------ | ------- | ---------------------------------------------- |
| TACZ 升级导致事件/内部 API 变化 | 编译或运行失败 | 锚定 1.2.0，元数据声明兼容范围，升级前回归                       |
| `full_override` 与其它模组冲突 | 伤害重复/丢失 | 提供 `override_armor_ignore` 兼容模式                |
| 依赖 GunsmithLib 导致 GPL 传染 | 许可证受限 | 核心自研，GunsmithLib 改为可选软兼容                       |
| 高精度枪包性能问题 | 帧数骤降 | 文档标注推荐精度上限                                     |
| 配置写错导致崩溃 | 开不了服 | 强制默认值 + 回退 + `/tacz-genuine-overhaul validate` |
| 配置版本错配 | 行为异常 | 版本号 + 迁移 + 高版本拒绝加载                             |
| 与 FirstAid/DoxAmmo 重复结算 | 伤害翻倍 | 兼容开关默认关闭，文档说明                                  |

## 2. 可执行 TODO

### 阶段 0：基线
- [ ] 建 Forge 1.20.1 空工程，能加载 TACZ 1.2.0
- [ ] 确定模组 ID、命名空间、许可证
- [ ] 阅读 tacwiki 枪包规范，跑通一个最小枪包

### 阶段 1：最小链路
- [ ] 监听 `EntityHurtByGunEvent.Pre`，打印枪械 ID / 命中坐标 / 原始伤害
- [ ] 写第一版 `PartResolver`：只判头 / 胸 / 四肢
- [ ] 写第一版 `penetrationTable`：3 级子弹 × 3 级护甲
- [ ] 用测试枪 + 测试假人跑通“命中 → 部位 → 穿透 → 伤害”日志

### 阶段 2：配置系统
- [ ] 实现 `ConfigManager`，加载 `core.json` + `combat/defaults.json`
- [ ] 实现三层覆盖合并
- [ ] 实现 `/tacz-genuine-overhaul reload`
- [ ] 实现 `/tacz-genuine-overhaul validate`
- [ ] 实现 `/tacz-genuine-overhaul debug on|off`
- [ ] 实现 `/tacz-genuine-overhaul testhit`

### 阶段 3：完整规则
- [ ] 接入 `groups.json` / `ammo.json` / `armor.json`
- [ ] 接入 `parts/humanoid.json` 的横向手臂判定
- [ ] 接入 `injuries/default.json`
- [ ] 实现护甲耐久损耗
- [ ] 实现 `full_override` 模式

### 阶段 4：枪包
- [ ] 建 `example_gunpack`，写 `gunpack.meta.json`
- [ ] 添加测试枪
- [ ] 用 groups 与 overrides 两种方式接入核心规则

### 阶段 5：测试与发布
- [ ] 完成 `docs/06-TESTING.md` 全部矩阵
- [ ] 完成兼容性测试
- [ ] 写 `README.md` / `CHANGELOG.md` / 用户文档
- [ ] 发布前检查清单全过

### 阶段 6：可选依赖评估
- [ ] 评估 GunsmithLib：是否需要 Lua/配件扩展，确认 GPL 合规
- [ ] 评估 TaczFixes：直接依赖还是参考重写
- [ ] 评估 Arcana 开源版：是否用其 Action 系统编排机制
- [ ] 输出《依赖决策记录》