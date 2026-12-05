# 03 · 核心伤害管线与工程架构
## 1. 伤害结算流程

玩家开枪  
→ TACZ 生成弹体 / 命中  
→ EntityHurtByGunEvent.Pre（服务端）  
├─ 读取枪械 ID → 匹配规则组（groups / overrides）  
├─ 读取弹药 → 子弹等级（ammo.json）  
├─ 读取目标护甲 → 护甲等级（armor.json）  
├─ 计算命中部位（parts/humanoid.json）  
├─ 查 penetrationTable → 穿透率  
├─ 查 bluntRatio → 钝伤比例  
├─ 应用 partMultipliers  
├─ 结算护甲耐久损耗  
├─ 结算生命伤害（穿透 + 钝伤）  
├─ 施加伤情（injuries/default.json）  
└─ 输出 debug 日志  
→ 事件结束 / 或取消原事件由本模组接管

## 2. 两种引擎模式
| 模式 | 行为 | 适用 |
|---|---|---|
| `override_armor_ignore` | 动态计算有效穿透率，覆盖 `armor_ignore`，交给 TACZ 原生公式结算 | 第一阶段；兼容性最好 |
| `full_override` | 在 `.Pre` 取消原事件，完全自研结算 | 第二阶段；完全掌控 |
**开发顺序**：先跑通 `override_armor_ignore`，验证配置链路，再切 `full_override`。
## 3. 服务端 / 客户端分离
- **服务端**：全部伤害计算、配置加载、事件监听、指令执行。
- **客户端**：仅 HUD、音效、动画提示；不参与任何数值结算。
- 兼容层加载时判断 `FMLEnvironment.dist`，**专用服务器不得加载客户端类**。
## 4. 包结构

com.example.tacz_genuine_overhaul
├── TaczGenuineOverhaul.java # 主类  
├── event/  
│ ├── GunHitHandler.java # EntityHurtByGunEvent 监听  
│ └── ReloadHandler.java # 配置热重载触发  
├── combat/  
│ ├── DamageEngine.java # 结算入口（模式分派）  
│ ├── PartResolver.java # 部位判定  
│ ├── PenetrationResolver.java# 甲弹对抗  
│ └── DamageResult.java # 结算结果对象  
├── config/  
│ ├── ConfigManager.java # 加载/合并/校验/热重载  
│ ├── model/ # 与 JSON 对应的 POJO  
│ │ ├── CoreConfig.java  
│ │ ├── CombatDefaults.java  
│ │ ├── GroupRules.java  
│ │ ├── AmmoRules.java  
│ │ ├── ArmorMap.java  
│ │ ├── PartConfig.java  
│ │ └── InjuryConfig.java  
│ └── Migration.java # 版本迁移  
├── injury/  
│ └── InjuryApplier.java # 伤情施加  
├── command/  
│ └── TaczGenuineOverhaulCommand.java # /tacz-genuine-overhaul reload | debug | validate | testhit  
├── compat/  
│ ├── FirstAidCompat.java # 可选  
│ ├── DoxAmmoCompat.java # 可选  
│ └── GunsmithLibCompat.java # 可选  
└── util/  
└── DebugLog.java

## 5. 关键类职责
- **`GunHitHandler`**：只负责从事件取数据、调 `DamageEngine`、写回结果或取消事件。**不含业务规则。**
- **`DamageEngine`**：纯计算，输入 `DamageContext`，输出 `DamageResult`。**不碰 Minecraft 世界对象**，便于单元测试。
- **`ConfigManager`**：单例，持有合并后的规则快照；重载时原子替换。
- **`PartResolver`**：输入实体 + 命中坐标，输出部位枚举；所有阈值来自配置。
## 6. 调试命令
| 指令                                                  | 作用              |
| --------------------------------------------------- | --------------- |
| `/tacz-genuine-overhaul reload`                     | 重新加载全部配置，原子生效   |
| `/tacz-genuine-overhaul validate`                   | 校验配置，输出可疑字段与行号  |
| `/tacz-genuine-overhaul debug on\|off`              | 开关伤害分解日志        |
| `/tacz-genuine-overhaul testhit <部位> <子弹等级> <护甲等级>` | 不实际开枪，模拟一次结算并打印 |