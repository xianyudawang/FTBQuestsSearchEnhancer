# FTB Quests Search Enhancer

xianyudawang · LGPL-3.0-only

此分支面向 Minecraft 1.20.1（Forge）。[Minecraft 1.21.1（NeoForge）分支](https://github.com/xianyudawang/FTBQuestsSearchEnhancer/tree/1.21.1)

## 安装与前置模组

将对应 Minecraft 版本和加载器的本模组 JAR 放入客户端的 `mods` 目录。下表列出本项目使用的依赖版本，手动安装时可以按这组版本搭配。

| 模组 | 用途 | 1.20.1 · Forge 47.4.20 | 1.21.1 · NeoForge 21.1.265 |
| --- | --- | --- | --- |
| FTB Quests | 必装，提供任务书 | 2001.4.14 | 2101.1.39 |
| FTB Library | 必装，提供 FTB 界面和基础功能 | 2001.2.10 | 2101.1.40 |
| FTB Teams | 必装，FTB Quests 的前置 | 2001.3.1 | 2101.1.9 |
| Architectury API | 必装，FTB Quests 和 FTB Library 的前置 | 9.2.14 | 13.0.11 |
| FTB XMod Compat | 可选，提供任务奖励查询联动 | 2.1.3 | 21.1.14 |
| Just Enough Items（JEI） | 可选，显示任务奖励的获取来源 | 15.20.0.118 | 19.53.0.425 |

## 使用

打开 FTB Quests 任务书并按 **Ctrl + F**。同一个搜索框也能匹配任务副标题、描述、目标和奖励的显示名称。选择任务链接可以定位到该链接对应的任务。

如果同时安装 FTB XMod Compat 和 JEI，可从物品的获取来源反查任务奖励。FTB 允许搜索的任务即使未满足开始条件，也能列出符合展示条件的奖励。任务进度和奖励领取仍由 FTB Quests 处理。

## 构建

Forge 版使用 JDK 17、ForgeGradle 和官方 Mojang 映射。NeoForge 版使用 JDK 21 和 ModDevGradle。两个版本共用 `common/` 中的任务搜索源码。

从工程根目录打开 PowerShell。将 `JAVA_HOME` 指向该版本所需的 JDK，然后执行对应命令。

```powershell
.\forge\gradlew.bat -p forge build
.\neoforge\gradlew.bat -p neoforge build
```

发行包在各自的 `build/libs`。可以把命令最后的 `build` 换成 `runClient` 启动带开发依赖的客户端。
