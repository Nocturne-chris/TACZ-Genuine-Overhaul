# 02 · 参考实现调研

> 所有链接与用途。**“依赖”= 作为运行前置；“参考”= 只读代码/配置，自己重写。**

## 1. 基础平台

### TACZ 本体
- GitHub（GPL-3.0）：`https://github.com/MCModderAnchor/TACZ`
- 枪包规范 Wiki：`https://tacwiki.mcma.club/zh/`
- 扩展 API 参考（DeepWiki）：`https://deepwiki.com/machinacanis/TACZ`
- **用途**：必须依赖。

## 2. 可参考架构

### Arcana（开源版）
- GitHub：`https://github.com/Hamster-Baron/TACZ-Arcana`
- Releases：`https://github.com/Hamster-Baron/TACZ-Arcana/releases`
- Wiki：`https://hamsterbaron.gitbook.io/hamsterbaron`
- CurseForge：`https://www.curseforge.com/minecraft/mc-mods/tacz-arcana-timeless-and-classics-guns`
- **定位**：公开版剥离了加密包加载能力，其余功能与官方一致。
- **可学**：Trigger / Flags / Condition / Action 四块积木的机制编排架构；Dictionary / Attachment / Lore 三种绑定方式。
- **决策**：参考架构为主；是否依赖其开源版承载部分机制编排，在 06 阶段评估。

## 3. 可直接复用（MIT / 宽松）

### TaczFixes
- GitHub：`https://github.com/3SCR1P7/TaczFixes`
- 许可证：**MIT**
- **可复用功能**：四肢伤害倍率、连射散布惩罚、跳弹、子弹穿透玻璃、枪械耐久、开火阻挡、水下阻止射击、配件独立 Lua 动画状态机、枪包自定义 HTML HUD。
- **决策**：优先参考其实现；若直接依赖，功能作为“输入层”供核心管线消费。

### FirstAid Compat
- CurseForge：`https://www.curseforge.com/minecraft/mc-mods/tacz-firstaid-compat`
- 许可证：**MIT**
- **可复用点**：TACZ 子弹的精确 3D 命中箱检测（头/躯干/手臂/腿/脚）；肢体→躯干伤害溢出（手臂→躯干 80%，腿→躯干 80%，脚→躯干 40%）；分部位护甲保护计算。
- **决策**：参考其坐标转换与部位判定；**不直接依赖**，避免与 FirstAid 伤害管线耦合。

## 4. 仅参考配置/功能（闭源）

### WarZTacZBullet（付费闭源）
- MineBBS：`https://www.minebbs.com/resources/warztaczbullet-tacz.15763/`
- **价值**：公开的 `Combat.yml` 是一份调通的“规则表”。
- **可抄结构**：
  - `engine.mode: "preset"` — 内置规则
  - `bullet.levelMatchRules` — 关键词 → 子弹等级（如 `"M61=>6"`）
  - `partResolver` — 按高度比例判定部位（头 `0.82`、胸 `0.58`）
  - `chestMap` — 原版护甲 → 护甲等级（铁=3、钻石=4）
- **决策**：**只参考配置结构，代码自研。** 无法依赖，也不应依赖。

### DoxAmmo（闭源免费）
- CurseForge：`https://www.curseforge.com/minecraft/mc-mods/doxammo-tacz`
- **价值**：功能列表即需求规格。
- **可借鉴**：弹药类型（FMJ/HP/AP）数据驱动、自定义弹匣队列（装填/退弹）、防弹护甲（背心/头盔）、分部位枪击管线、`ammo_config.json` 热编辑。
- **决策**：**只做需求参考，代码自研。**

## 5. 参考对照表

| 功能 | 最佳参考来源 | 本项目策略 |
|---|---|---|
| 部位判定 | FirstAid Compat / WarZ 的 partResolver | 自研，配置驱动 |
| 甲弹对抗 | WarZ 的 levelMatchRules + penetrationTable | 自研，配置驱动 |
| 伤情效果 | DoxAmmo 功能列表 | 自研，配置驱动 |
| 机制编排 | Arcana 的 Trigger/Condition/Action | 参考架构，按需自研 |
| 四肢倍率/跳弹/耐久 | TaczFixes | 可选依赖或参考重写 |
| 枪包数据规范 | tacwiki | 必须遵循 |