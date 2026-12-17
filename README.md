# 发呆提示器 | Idle-Prompt

An open-source RWPP extension that detects player inactivity and displays configurable idle reminders.

## 功能

- 监测己方可移动单位的连续静止状态。
- 按可配置的静止时间识别发呆单位。
- 在 HUD 中显示发呆单位类型、数量及单位图标。
- 提供启用开关、常态显示、鼠标交互等选项。
- 提供六项外观/行为滑块设置，并在松开滑块后提交设置。
- 将设置保存在扩展独立数据目录中。

## 运行环境

- Rusted Warfare PC 版 1.15
- RWML 1.0.5 或更高版本
- RWPP 扩展 2.1.1 或更高版本
- 本仓库构建目标为 Java 8 字节码；运行时仍应遵循所安装 RWPP/RWML 版本的 Java 要求。

本项目目前提供桌面端 JAR，不提供 Android 专用构建。

## 构建

需要 JDK 17 和 Gradle 8.14.3（或兼容的较新 Gradle）。在项目根目录执行：

```bash
gradle clean jar
```

生成文件：

```text
build/libs/Idle-Prompt-1.0.33.jar
```

RWML、RWPP 和游戏 API 仅作为 `compileOnly` 依赖，不会被打包进扩展 JAR；运行时由宿主提供。

## 安装

将生成的 `Idle-Prompt-1.0.33.jar` 放入 RWML 使用的 `extensions` 目录，然后通过 RWML/RWPP 启动器加载扩展。

## 源码恢复说明

由于原始开发工程未保留，本仓库中的 Java 文件由 `Idle-Prompt-1.0.33.jar` 使用 CFR 0.152 反编译恢复，再进行必要的类型修正以使其可重新编译。它们不是最初编写时的原始源码；格式、局部变量名称和部分编译器生成结构可能与原项目不同。

恢复后的源码已在 JDK 21 环境下，使用 RWML 1.0.5 游戏库和 RWPP Client 2.2.0 API JAR 进行 Java 8 目标编译。编译成功不等于完成了所有游戏内功能回归测试；发布前仍应在目标 RWPP/RWML 环境中实测。

## 许可证

本仓库扩展自身的源码采用 MIT License。RWML、RWPP、Compose 及 Rusted Warfare 相关 API 为独立依赖，分别遵循其各自许可证。
