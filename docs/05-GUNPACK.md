# 05 · 自定义枪包开发
## 1. 命名空间
- 枪包命名空间：`example_gunpack`
- **禁止**使用 `tacz` 作为命名空间
- 枪械 ID 格式：`example_gunpack:<name>`
## 2. 枪包目录结构

src/main/resources/  
├── gunpack.meta.json  
├── data/  
│ └── example_gunpack/  
│ ├── guns/ # 枪械 JSON  
│ ├── ammo/ # 弹药 JSON  
│ └── attachments/ # 配件 JSON  
└── assets/  
└── example_gunpack/  
├── models/  
├── textures/  
├── sounds/  
└── lang/

## 3. `gunpack.meta.json`

```json
{
  "namespace": "example_gunpack",
  "version": "1.0.0",
  "dependencies": {
    "tacz": "[1.2.0,)"
  }
}
```

必须声明对 TACZ 的版本依赖。

## 4. 枪械 JSON 原则

- **只写基础数据**：伤害、射速、后坐力、模型引用、音效引用。
    
- **不写核心伤害规则**：部位倍率、穿透表、伤情全部由核心模组的 config 决定。
    
- 枪械 ID 要稳定，改名会破坏 `groups.json` 的 `match` 和 `overrides/` 的文件名对应。
    

## 5. 接入核心规则

两种方式：

**方式 A：组匹配**  
在 `combat/groups.json` 的某个组 `match` 中加入 `example_gunpack:*_rifle`，所有符合命名的枪自动继承该组规则。

**方式 B：单枪覆盖**  
在 `overrides/example_gunpack_rifle_test.json` 中写差异字段，`inherit` 指定基础组。

```json

{
  "version": 1,
  "gun": "example_gunpack:rifle_test",
  "inherit": "rifle",
  "partMultipliers": { "head": 4.2 }
}
```

## 6. 用 Dictionary 绑定机制（若启用 Arcana 开源版）

- 在枪包中放置索引文件，指定枪械 ID → 机制列表。
    
- 机制本身由 Arcana 的 Trigger/Condition/Action 定义，与核心伤害管线解耦。
    
- 核心管线只负责“结算”，机制负责“触发条件”。
    

## 7. 校验流程

1. `/tacz-genuine-overhaul validate` 检查 config 是否能匹配到所有枪械 ID。
    
2. `/tacz-genuine-overhaul debug on` 开一枪，确认日志里的 `gun=` 与预期组一致。
    
3. 若走 `overrides/`，确认文件名与枪 ID 的映射规则（非法字符替换为 `_`）。