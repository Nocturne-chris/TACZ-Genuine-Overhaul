> 你不需要看源码。改 `config/tacz_genuine_overhaul/` 下的 JSON，执行 `/tacz-genuine-overhaul reload`，立刻生效。
## 1. 字段速查
| 文件 | 关键字段 | 作用 |
|---|---|---|
| `core.json` | `engine.mode` | `override_armor_ignore`（温和）/ `full_override`（完全接管） |
| `core.json` | `debug.*` | 打开伤害分解日志 |
| `combat/defaults.json` | `partMultipliers` | 各部位伤害倍率 |
| `combat/defaults.json` | `penetrationTable` | 子弹等级 × 护甲等级 → 穿透率 |
| `combat/defaults.json` | `bluntRatio` | 未穿透部分转钝伤的比例 |
| `combat/groups.json` | `groups.<名>.match` | 哪些枪属于这个组（支持 `*`） |
| `combat/ammo.json` | `bulletLevelRules` | 弹药名关键词 → 子弹等级 |
| `combat/armor.json` | `armorLevels` | 护甲 ID → 护甲等级 |
| `parts/humanoid.json` | `heightRatios` | 按高度比例判定部位 |
| `injuries/default.json` | `injuries[]` | 伤情触发条件与效果 |
## 2. 常见改法
### 2.1 让爆头一枪死
1. `combat/defaults.json` → `partMultipliers.head` 调到 `10.0`。
2. 或只对狙击枪生效：`combat/groups.json` → `sniper.partMultipliers.head = 12.0`。
3. `/tacz-genuine-overhaul reload`。
### 2.2 让 5 级弹打穿 5 级甲
`combat/defaults.json` → `penetrationTable["5"]["5"] = 1.0`。  
若要 5 级弹打 6 级甲仍部分穿透：`penetrationTable["5"]["6"] = 0.7`。
### 2.3 给腿部加骨折
`injuries/default.json` 追加：
```json
{
  "id": "fracture_leg",
  "trigger": { "part": ["leg","foot"], "minDamage": 6 },
  "effect": "minecraft:slowness",
  "duration": 300,
  "amplifier": 2
}
```

### 2.4 新弹种登记

`combat/ammo.json` → `bulletLevelRules` 加一行：

```json
{ "pattern": "*M995*", "level": 6 }
```

顺序从上到下匹配，`default` 放最后。

### 2.5 新护甲模组登记

`combat/armor.json` → `armorLevels` 加：

```json
"myarmormod:*_plate": 5
```

### 2.6 某把枪单独调

新建 `overrides/example_gunpack_ak47_custom.json`：

```json
{
  "version": 1,
  "gun": "example_gunpack:ak47_custom",
  "inherit": "rifle",
  "partMultipliers": { "head": 4.5 }
}
```

## 3. 调试

- `/tacz-genuine-overhaul debug on` → 开一枪，看日志：
    ```
    [tacz-genuine-overhaul] hit entity=Zombie part=chest bulletLv=3 armorLv=2
            penRate=0.60 bluntRatio=0.40 partMult=1.0
            raw=12.0 -> pen=7.2 blunt=1.92 -> final=9.12
    
    ```
    
- `/tacz-genuine-overhaul validate` → 检查所有配置，列出可疑字段。
    
- `/tacz-genuine-overhaul testhit head 5 5` → 不实际开枪，模拟结算。
    

## 4. 改坏了怎么办

- 删掉对应 JSON 文件 → 自动用默认值。
    
- `/tacz-genuine-overhaul validate` 会指出语法错误行号。
    
- 重载失败时旧配置继续生效，不会半新半旧。