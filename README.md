# FTB Quests Search Enhancer

xianyudawang · LGPL-3.0-only

此分支面向 Minecraft 26.1.2（NeoForge）。[下载 26.1.2 客户端模组](https://github.com/xianyudawang/FTBQuestsSearchEnhancer/releases/tag/v1.0.0-mc26.1.2)

其他版本见 [Minecraft 1.21.1（NeoForge）分支](https://github.com/xianyudawang/FTBQuestsSearchEnhancer/tree/1.21.1)和 [Minecraft 1.20.1（Forge）分支](https://github.com/xianyudawang/FTBQuestsSearchEnhancer/tree/1.20.1)。

## 安装与前置模组

本模组仅需在客户端安装即可正常使用。

将对应 Minecraft 版本和加载器的 JAR 放入客户端的 `mods` 目录。前置也要选同一 Minecraft 版本、同一加载器的发行包。

| Minecraft | 加载器 | 构建版本 |
| --- | --- | --- |
| 1.20.1 | Forge 47.x。搭配 FTB Teams 2001.3.1 时，选 `≥47.1.47、<48` | 47.4.20 |
| 1.21.1 | NeoForge `≥21.1.0、<21.2`。搭配 JEI 19.53.0.425 时，选 `≥21.1.238、<21.2` | 21.1.265 |
| 26.1.2 | NeoForge `≥26.1.2.71、<26.2`。搭配 JEI 29.54.0.123 时，选 `≥26.1.2.99、<26.2` | 26.1.2.130 |

| 必装模组 | 1.20.1 · Forge | 1.21.1 · NeoForge | 26.1.2 · NeoForge |
| --- | --- | --- | --- |
| FTB Quests | `≥2001.1.1、<2002` | `≥2101.1.0、<2102` | `≥26.1.2.10、<26.2` |
| FTB Library | `≥2001.1.3、<2002` | `≥2101.1.1、<2102` | `≥26.1.2.12、<26.2` |
| FTB Teams | `≥2001.1.4` | `≥2101.1.0` | `≥26.1.2.5` |
| Architectury API | `≥9.0.8` | `≥13.0.6` | 无需安装 |

FTB Quests 和 FTB Library 的范围与本模组的加载声明一致。FTB Teams 和 Architectury API 的下限来自 FTB 依赖的声明。选用更新的 FTB 模组时，也要满足它们各自在加载器和其他前置上的最低版本要求。构建使用的完整搭配见 [1.20.1 配置](forge/gradle.properties)、[1.21.1 配置](neoforge/gradle.properties)和 [26.1.2 配置](neoforge-26.1.2/gradle.properties)。

部分早期 Forge 版 FTB Quests（例如 2001.1.1）还要求安装 Item Filters，最低为 `2001.1.0-build.55`。请按整合包使用的 FTB Quests 版本选择配套前置。

## 使用

打开 FTB Quests 任务书并按 **Ctrl + F**。同一个搜索框也能匹配任务副标题、描述、目标和奖励的显示名称。选择任务链接可以定位到该链接对应的任务。

26.1.2 版保留 FTB 原生标题和任务 ID 匹配。输入至少 5 个字符即可匹配部分 ID。原生搜索未命中时，模组再检查任务内容。可搜索的任务仍由 FTB Quests 决定。

任务奖励反查需要额外安装 FTB XMod Compat 和 Just Enough Items（JEI）。开发客户端采用下列搭配。

| Minecraft | FTB XMod Compat | JEI | 其他前置 |
| --- | --- | --- | --- |
| 1.20.1 | 2.1.3 | 15.20.0.118 | — |
| 1.21.1 | 21.1.14 | 19.53.0.425 | — |
| 26.1.2 | 26.1.2.6 | 29.54.0.123 | MezzConfig 0.7.1 |

1.21.1 的奖励反查增强适用于带任务可搜索性检查的 FTB XMod Compat（从 21.1.3 开始）。如果整合包用 21.1.0–21.1.2，奖励反查沿用 FTB 的原有行为，任务书搜索仍可匹配任务内容。任务进度和奖励领取由 FTB Quests 处理。

## 构建

Forge 版使用 JDK 17、ForgeGradle 和官方 Mojang 映射。NeoForge 版使用 ModDevGradle，1.21.1 需要 JDK 21，26.1.2 需要 JDK 25。三个版本共用 `common/` 中的任务文本提取逻辑。

从工程根目录打开 PowerShell。将 `JAVA_HOME` 指向该版本所需的 JDK，然后执行对应命令。

```powershell
.\forge\gradlew.bat -p forge build
.\neoforge\gradlew.bat -p neoforge build
.\neoforge-26.1.2\gradlew.bat -p neoforge-26.1.2 build
```

发行包在各自的 `build/libs`。可以把命令最后的 `build` 换成 `runClient` 启动带开发依赖的客户端。
