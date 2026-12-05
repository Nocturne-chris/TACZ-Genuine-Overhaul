# 04 · 配置系统设计
> **核心原则：代码只做通用结算引擎，所有数值/规则/映射/倍率/伤情全部来自 config。**  
> 用户改 config 就能改玩法，不需要碰 Java。
## 1. 目录结构

config/  
└── tacz_genuine_overhaul/  
      ├── core.json  
      ├── combat/  
      │ ├── defaults.json  
      │ ├── groups.json  
      │ ├── ammo.json  
      │ └── armor.json  
      ├── parts/  
      │ └── humanoid.json  
      ├── injuries/  
      │ └── default.json  
      └── overrides/  
      └── <gun_id>.json

## 2. 优先级

defaults.json → groups.json → overrides/<gun_id>.json → 运行时临时覆盖

每层只写差异，未写字段继承上一层。
## 3. 各文件字段
### 3.1 `core.json`

```json
{
  "version": 1,
  "debug": {
    "logHitParts": true,
    "logDamageBreakdown": false,
    "logArmorResolve": false
  },
  "engine": {
    "mode": "override_armor_ignore",
    "cancelVanillaEvent": false,
    "serverOnly": true
  },
  "compat": {
    "firstAid": true,
    "doxAmmo": false,
    "gunsmithLib": false
  }
}
```

`engine.mode`：`override_armor_ignore` | `full_override`
`cancelVanillaEvent`：仅 `full_override` 下生效
兼容开关关闭后完全不走对应代码路径

### 3.2 `combat/defaults.json`

```json

{
  "version": 1,
  "partMultipliers": {
    "head": 4.0, "chest": 1.0, "stomach": 0.9,
    "arm": 0.6, "leg": 0.55, "foot": 0.45
  },
  "overflow": {
    "arm_to_chest": 0.8, "leg_to_stomach": 0.8, "foot_to_stomach": 0.4
  },
  "penetrationTable": {
    "1": { "1": 1.0, "2": 0.6, "3": 0.3, "4": 0.1 },
    "2": { "1": 1.0, "2": 0.9, "3": 0.6, "4": 0.3 },
    "3": { "1": 1.0, "2": 1.0, "3": 0.85, "4": 0.55 },
    "4": { "1": 1.0, "2": 1.0, "3": 1.0, "4": 0.8 },
    "5": { "1": 1.0, "2": 1.0, "3": 1.0, "4": 1.0 },
    "6": { "1": 1.0, "2": 1.0, "3": 1.0, "4": 1.0 }
  },
  "bluntRatio": { "1": 0.3, "2": 0.4, "3": 0.5, "4": 0.6, "5": 0.7, "6": 0.8 },
  "fallback": {
    "unknownBulletLevel": 1,
    "unknownArmorLevel": 1,
    "unknownPart": "chest"
  }
}
```

 `penetrationTable[子弹等级][护甲等级] = 穿透率`
 `bluntRatio[护甲等级]` = 未穿透部分转化钝伤比例
 `fallback` 保证写错/漏写不崩

### 3.3 `combat/groups.json`

```json

{
  "version": 1,
  "groups": {
    "rifle": {
      "match": ["tacz:ak47", "tacz:m4a1", "example_gunpack:*_rifle"],
      "partMultipliers": { "head": 3.5, "chest": 1.0 },
      "rpmCap": 900
    },
    "sniper": {
      "match": ["tacz:awp", "example_gunpack:*_sniper"],
      "partMultipliers": { "head": 5.0, "chest": 1.2 },
      "penetrationBonus": 1
    },
    "pistol": {
      "match": ["tacz:glock", "example_gunpack:*_pistol"],
      "partMultipliers": { "head": 3.0, "chest": 0.9 }
    }
  }
}
```

`match` 支持精确 ID 与 `*` 通配符
组内字段覆盖 defaults，未写继承
`penetrationBonus` 叠加到子弹等级
  
### 3.4 `combat/ammo.json`

```json

{
  "version": 1,
  "bulletLevelRules": [
    { "pattern": "*AP*",  "level": 5 },
    { "pattern": "*M61*", "level": 5 },
    { "pattern": "*FMJ*", "level": 3 },
    { "pattern": "*HP*",  "level": 2 },
    { "pattern": "default","level": 1 }
  ],
  "ammoOverrides": {
    "tacz:ammo_762x39": { "level": 3, "blunt": 0.2 }
  }
}
```

匹配顺序：`ammoOverrides` 精确 → `bulletLevelRules` 顺序 → `default`。

### 3.5 `combat/armor.json`

```json

{
  "version": 1,
  "armorLevels": {
    "minecraft:leather_helmet": 1,
    "minecraft:iron_helmet": 3,
    "minecraft:diamond_helmet": 4,
    "minecraft:netherite_helmet": 5,
    "myarmormod:*_plate": 5
  },
  "durabilityDamage": { "1": 1.0, "2": 1.5, "3": 2.0, "4": 3.0, "5": 4.0 },
  "defaultArmorLevel": 1
}
```

### 3.6 `parts/humanoid.json`

```json

{
  "version": 1,
  "heightRatios": {
    "head":   { "min": 0.82, "max": 1.00 },
    "chest":  { "min": 0.58, "max": 0.82 },
    "stomach":{ "min": 0.45, "max": 0.58 },
    "arm":    { "min": 0.40, "max": 0.70, "sideOffset": 0.25 },
    "leg":    { "min": 0.10, "max": 0.45 },
    "foot":   { "min": 0.00, "max": 0.10 }
  },
  "sideDetection": true,
  "fallback": "chest"
}
```

高度比例基于实体碰撞箱归一化；`sideOffset` 用于手臂横向判定。

### 3.7 `injuries/default.json`

```json

{
  "version": 1,
  "injuries": [
    {
      "id": "bleeding",
      "trigger": { "part": ["arm","leg","stomach"], "minPenetration": 0.6 },
      "effect": "minecraft:weakness",
      "duration": 200,
      "amplifier": 0
    },
    {
      "id": "fracture",
      "trigger": { "part": ["leg","foot"], "minDamage": 8 },
      "effect": "minecraft:slowness",
      "duration": 300,
      "amplifier": 2
    }
  ]
}
```

不认识的 `effect` 记录警告并跳过，不崩。

### 3.8 `overrides/<gun_id>.json`

```
{
  "version": 1,
  "gun": "example_gunpack:ak47_custom",
  "inherit": "rifle",
  "partMultipliers": { "head": 4.2 },
  "ammoLevel": 4,
  "notes": ""
}
```

## 4. 加载器实现要点

- 用 **Gson** 解析（Minecraft 自带），不用 Forge Config TOML 存嵌套结构。
    
- 每份文件对应一个 POJO，字段名与 JSON 键一一对应。
    
- 加载顺序：`defaults → groups → ammo/armor → parts → injuries → overrides`，后加载覆盖前加载。
    
- 合并时只覆盖非 null 字段。
    

```java

CombatRule merged = defaults
    .merge(groups.get(groupId))
    .merge(overrides.get(gunId));
    
```

## 5. 强制默认值与回退

- 字段缺失 = 用默认；文件缺失 = 用默认；解析失败 = 用默认 + WARN。
    
- 范围校验：倍率 `>0`、比例 `0~1`、等级 `1~6`，越界夹取 + 警告。
    
- **绝不因用户写错 config 导致崩溃或开不了服。**
    

## 6. 热重载

- `/tacz-genuine-overhaul reload` 指令 + 可选 `FileWatcher` 监听目录。
    
- 重载时**原子替换**已解析规则对象，避免半新半旧。
    
- 失败：保留旧配置，输出 Gson 的 `JsonSyntaxException` 行号。
    

## 7. 调试日志格式

```
[tacz-genuine-overhaul] hit entity=Zombie part=chest bulletLv=3 armorLv=2
        penRate=0.60 bluntRatio=0.40 partMult=1.0
        raw=12.0 -> pen=7.2 blunt=1.92 -> final=9.12
```
## 8. 配置版本与迁移

- 每份文件带 `"version": 1`。
    
- 低版本 → 自动迁移（补新字段默认值、重命名旧键）。
    
- 高版本 → 拒绝加载该文件并提示，回退默认。
    
- 迁移日志写入 `config/tacz_genuine_overhaul/migration.log`。
    

## 9. 落地检查清单

- [ ] 游戏数值零硬编码，代码里只有 `1.0` 这类中性常量
    
- [ ] 每个 config 缺失/损坏都能启动
    
- [ ] 字段越界有夹取 + 警告
    
- [ ] `/tacz-genuine-overhaul reload` 原子生效
    
- [ ] `/tacz-genuine-overhaul validate` 能定位文件+字段
    
- [ ] debug 日志能完整还原一次伤害链
    
- [ ] 三层覆盖优先级有单元测试
    
-  [ ] 版本迁移有测试用例