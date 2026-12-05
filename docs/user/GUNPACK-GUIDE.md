# 用户枪包指南 · 从零添加一把枪
## 1. 准备
- 命名空间：`your_pack`（**不要用 `tacz`**）
- 目录：

your_pack/  
├── gunpack.meta.json  
├── data/your_pack/guns/  
└── assets/your_pack/

## 2. `gunpack.meta.json`
```json
{
"namespace": "your_pack",
"version": "1.0.0",
"dependencies": { "tacz": "[1.2.0,)" }
}
```

## 3. 写一把枪

`data/your_pack/guns/my_rifle.json` 只写基础数据：

- 伤害、射速、后坐力
    
- 模型、贴图、音效引用

**不要**在这里写部位倍率、穿透表、伤情——那些归核心模组 config 管。

## 4. 让它接入核心规则

**方式 A：组匹配（推荐）**  
在 `config/tacz_genuine_overhaul/combat/groups.json` 的 `rifle.match` 里加：

```json
"your_pack:*_rifle"
```

所有以 `_rifle` 结尾的枪自动继承步枪组规则。

**方式 B：单枪覆盖**  
新建 `config/tacz_genuine_overhaul/overrides/your_pack_my_rifle.json`：

```json
{
  "version": 1,
  "gun": "your_pack:my_rifle",
  "inherit": "rifle",
  "partMultipliers": { "head": 4.5 }
}
```

## 5. 验证

1. `/tacz-genuine-overhaul validate` → 确认枪 ID 能被某个组或覆盖匹配到。
    
2. `/tacz-genuine-overhaul debug on` → 开一枪，日志里 `gun=your_pack:my_rifle`，组名正确。
    
3. 检查伤害分解是否符合预期。
    

## 6. 常见问题

| 问题      | 原因              | 解决                                           |
| ------- | --------------- | -------------------------------------------- |
| 枪不生效    | 命名空间写成 `tacz`   | 改成自己的命名空间                                    |
| 规则没匹配上  | `match` 通配符写错   | 用 `/tacz-genuine-overhaul validate` 查看未匹配 ID |
| 覆盖文件不生效 | 文件名与枪 ID 映射不对   | 非法字符用 `_` 替换，如 `your_pack_my_rifle.json`     |
| 伤害为 0   | `inherit` 的组不存在 | 检查 `groups.json` 组名                          |