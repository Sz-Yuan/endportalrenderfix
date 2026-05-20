# EndPortalRenderFix

末地传送门渲染修复 —— 强制渲染末地传送门的所有六个面。

原版末地传送门会裁切部分面，导致从某些角度看过去"缺面"或透明。本模组让六个面全部正常显示。

## 依赖

- Fabric Loader >=0.19.2
- Fabric API
- Cloth Config >=26.1.154

## 安装

把 jar 放进 `.minecraft/mods/` 目录。

## 配置

安装 ModMenu 后可在模组列表中点击配置，也可直接编辑 `.minecraft/config/endportalrenderfix.json`：

```json
{
  "enable": true
}
```

设为 `false` 恢复原版渲染行为。
