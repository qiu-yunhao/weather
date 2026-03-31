# Weather

> 我用 Jetpack Compose 做了一个原生 Android 天气应用，希望把“能跑起来的天气页面”继续推进成“有完整产品感和工程结构的移动端项目”。

## 项目简介

这个项目是我用来实践 Android 现代开发方式的一次完整尝试。除了基础的天气查询，我也把城市管理、定位识别、本地缓存、用户偏好持久化、主题系统和中英文切换都一起纳入了设计范围。

这个仓库也是我做 `Vibe Coding` 的一次阶段性记录。我不是把 CodeX 当成“替我一键生成项目”的工具来用，而是把它当成协作式开发助手，帮助我一起梳理架构、推进页面实现、补齐功能链路、整理文档，以及在反复迭代时保持上下文连续。

我在实现这个项目时，重点关注了三件事：

- 我希望界面足够轻盈，使用起来像一个安静、克制的天气应用。
- 我希望代码结构清楚，后续继续扩展功能时不会越写越乱。
- 我希望项目不仅能展示 UI，还能体现数据流、架构分层和真实开发中的状态管理思路。

## Vibe Coding 说明

这个项目是我在 `Vibe Coding` 工作流下完成的 Android 项目，过程中我持续和 `CodeX` 配合推进开发。

我主要负责的部分包括：

- 明确产品方向和页面体验目标
- 决定功能范围、信息结构和交互取舍
- 审视代码组织方式，控制项目不要偏离预期
- 反复调整界面细节、主题表达和 README 叙述方式

`CodeX` 在这个项目里承担的是高频协作助手的角色，主要帮助我：

- 快速搭建和补全部分页面与功能实现
- 梳理已有代码结构，定位问题和解释实现链路
- 协助我推进多语言、主题、设置、数据流等细节
- 帮我一起维护 README、截图展示和项目说明

对我来说，这个项目的重点不只是“用了 AI 辅助”，而是我如何把 AI 放进真实开发流程里，让它参与实现，但仍然由我来主导产品判断、架构取舍和最终结果。

## 我做了什么

- 我用 `Jetpack Compose` 完成了整套 UI，并用 `Material 3` 组织交互和视觉层次。
- 我把工程拆成 `data / domain / presentation` 三层，让 UI、业务和数据来源职责更明确。
- 我接入了和风天气接口，支持当前天气、逐日预报、逐时预报、空气质量和生活指数。
- 我加入了定位与逆地理解析能力，让应用可以自动识别当前城市。
- 我用 `Room` 做城市与天气缓存，用 `DataStore` 保存主题、语言、温度单位和当前城市等偏好。
- 我实现了中英文切换、深浅主题、四季主题和动态背景装饰。
- 我用 `Hilt` 管理依赖注入，让 ViewModel、Repository 和数据源之间的关系更稳定。

## 仓库说明

- 这是一个 `Vibe Coding` 项目。
- 这个项目在开发过程中使用了 `CodeX` 作为辅助开发工具。
- 最终的功能范围、实现方向、架构组织和文档表达由我持续把控和迭代。

## 页面预览

这些截图都来自 [docs/screenshots](/C:/Users/qyh/Desktop/vibe_coding/weather/docs/screenshots)。

### 首页 / 当前天气

我把首页做成了“信息密度够高，但阅读压力不大”的形式，优先呈现当前温度、体感、湿度、风力、气压和今日重点信息。

![当前天气-首页](docs/screenshots/QQ20260330-214340.png)
![当前天气-亮点区](docs/screenshots/QQ20260330-214400.png)

### 预报中心

我把预报页拆成了四个 Tab，分别承载每日、逐时、空气和生活视图，让信息结构保持稳定，也方便我后续继续扩展图表和卡片。

![预报中心-每日趋势](docs/screenshots/QQ20260330-214428.png)
![预报中心-每日列表](docs/screenshots/QQ20260330-214441.png)
![预报中心-逐时趋势](docs/screenshots/QQ20260330-214452.png)
![预报中心-逐时列表](docs/screenshots/QQ20260330-214505.png)
![预报中心-空气质量](docs/screenshots/QQ20260330-214537.png)
![预报中心-生活指数](docs/screenshots/QQ20260330-214546.png)

### 城市管理

城市页是我用来承接定位城市、已保存城市和后续城市扩展能力的入口。

![城市管理](docs/screenshots/QQ20260330-214608.png)

### 设置与主题

设置页是我最希望做出“产品感”的页面之一。我把语言、温度单位和主题切换统一放在一个更轻松的界面里，也专门保留了四季主题的预览区域。

![设置页-默认中文](docs/screenshots/QQ20260330-214628.png)
![设置页-夏季主题](docs/screenshots/QQ20260330-214646.png)
![设置页-秋季主题](docs/screenshots/QQ20260330-214655.png)
![设置页-冬季主题](docs/screenshots/QQ20260330-214705.png)
![设置页-英文模式](docs/screenshots/QQ20260330-214720.png)

## 功能清单

| 模块 | 我实现的内容 |
| --- | --- |
| 当前天气 | 当前温度、体感温度、湿度、风速、气压、天气状态、今日重点卡片 |
| 预报中心 | 每日预报、逐时预报、空气质量、生活指数四类信息 |
| 城市管理 | 城市保存、删除、切换当前城市 |
| 城市搜索 | 搜索城市并写入本地数据库 |
| 定位能力 | 获取当前位置并识别为当前城市 |
| 个性化设置 | 语言切换、温度单位切换、深浅主题、四季主题、动态装饰 |
| 本地存储 | 城市列表缓存、天气缓存、偏好持久化 |

## 技术栈

### 开发语言与平台

- Kotlin
- Android SDK
- Java 17
- `minSdk 26`
- `targetSdk 35`

### UI 与交互

- Jetpack Compose
- Material 3
- Navigation Compose

### 架构与状态管理

- MVVM
- Clean Architecture 思路
- ViewModel
- Kotlin Flow / StateFlow

### 数据与网络

- Retrofit
- Moshi
- OkHttp
- Room
- DataStore Preferences

### 工程能力

- Hilt
- Kotlin Coroutines
- WorkManager
- Timber
- Play Services Location

## 我的架构思路

我没有把这个项目写成“所有逻辑都堆在 Activity 或 ViewModel 里”的形式，而是从一开始就按职责拆分。

```text
app/src/main/java/com/example/weatherapp
├── data
│   ├── local
│   ├── location
│   ├── mapper
│   ├── remote
│   └── repository/impl
├── di
├── domain
│   ├── model
│   ├── repository
│   └── usecase
└── presentation
    ├── localization
    ├── navigation
    ├── theme
    └── ui
```

### data 层

我把所有“数据从哪里来”的问题都放在这一层处理，包括：

- 网络请求
- Room 本地数据库
- DataStore 偏好存储
- 定位与逆地理解析
- DTO、Entity、Domain Model 之间的映射

这一层的目标是尽量把外部实现细节包起来，不让上层直接感知 Retrofit、Room 或接口结构。

### domain 层

我把业务抽象放在这里，让这层只表达“我要做什么”，而不是“我具体怎么做”。

- `model` 定义核心业务对象，比如 `City` 和 `Weather`
- `repository` 只定义能力边界
- `usecase` 负责把业务动作拆开，避免 ViewModel 直接堆太多逻辑

### presentation 层

这一层是我组织界面和状态的地方。

- Compose 页面负责显示
- ViewModel 负责聚合状态、触发业务调用
- Navigation 负责页面结构
- Theme 和 Localization 负责全局展示体验

我希望这一层能做到“UI 有自己的表达力，但不过度承担业务细节”。

## 我的数据流设计

这个项目里的主要数据流大致是这样：

```text
Compose UI
  -> ViewModel
  -> UseCase / Repository
  -> Remote API / Room / DataStore
  -> StateFlow
  -> Compose Recomposition
```

我比较在意这条链路是否顺畅，因为天气类应用本身就是典型的“多数据源 + 高频状态刷新”场景。如果数据流不清楚，后面加主题、语言、城市切换时就会很容易失控。

## 我重点处理的几个设计点

### 1. 网络请求和本地缓存如何配合

我不希望应用一进入页面就完全依赖网络，所以做了本地缓存兜底：

- 当前天气和部分预报信息优先复用本地缓存
- 网络失败时尽量回退到已有数据
- 弱网场景下尽量保持页面可用

### 2. 城市与定位如何协同

我希望定位不是“拿到经纬度就结束”，而是直接服务于城市体验：

- 启动后申请定位权限
- 识别当前位置并反查城市
- 如果该城市还没保存，就自动加入城市列表
- 同时把它设置为当前城市

### 3. 主题系统如何有层次感

我没有只停留在深浅模式，而是继续做了四季主题和动态装饰：

- 默认主题
- 自动时令主题
- 春 / 夏 / 秋 / 冬手动主题
- 设置页内直接预览主题效果

这样做的目的，是让“设置”不只是一个功能入口，而是一个有明显视觉反馈的区域。

### 4. 语言切换为什么做成全局

我把语言切换做成了应用级能力，而不是只改某一个页面文案：

- 语言偏好保存在 `DataStore`
- 应用启动时恢复语言设置
- 切换后通过应用级 Locale 更新整套资源
- 城市名等本地展示内容也会按语言重新刷新

这样做之后，整个 App 的资源、格式化文本和部分接口返回语言都能保持一致。

## 快速开始

### 1. 环境要求

- Android Studio 较新稳定版
- JDK 17
- Android SDK 35

### 2. 配置天气接口

我在项目里预留了以下 Gradle 配置项：

```properties
WEATHER_API_HOST=your_api_host_here
WEATHER_API_TOKEN=your_api_token_here
WEATHER_API_KEY=your_api_key_here
```

你可以把 [gradle.properties.example](/C:/Users/qyh/Desktop/vibe_coding/weather/gradle.properties.example) 的内容复制到本地 `gradle.properties`，再填入自己的配置。

补充说明：

- `WEATHER_API_HOST` 会被标准化为实际请求 Host
- `WEATHER_API_TOKEN` 和 `WEATHER_API_KEY` 至少配置一个更稳妥
- 不要把真实密钥提交到 GitHub

### 3. 构建项目

```bash
./gradlew assembleDebug
```

也可以直接使用 Android Studio 打开项目并运行 `app` 模块。

## 我建议的阅读顺序

如果你是想把这个仓库当成学习项目来看，我建议按下面的顺序读：

### 路线 1：先看应用入口

1. 从 `MainActivity` 看应用启动、权限申请和主题注入。
2. 看 `presentation/navigation` 理解页面切换方式。
3. 看 `presentation/ui` 理解界面模块划分。

### 路线 2：再看业务抽象

1. 看 `domain/model` 理解核心数据模型。
2. 看 `domain/repository` 理解接口边界。
3. 看 `domain/usecase` 理解业务动作的拆分方式。

### 路线 3：最后看数据落地

1. 看 `data/remote` 学接口封装。
2. 看 `data/local` 学 Room 和 DataStore。
3. 看 `data/repository/impl` 理解缓存、网络、偏好如何整合。
4. 看 `di` 理解 Hilt 依赖注入是怎么接起来的。

## 后续我还想继续完善的方向

- 增加单元测试、Repository 测试和 ViewModel 测试
- 增加 Compose UI Test
- 完善中文资源编码与文本一致性
- 增强天气图标与真实天气状态的映射
- 完善后台刷新与通知提醒能力
- 加入桌面小组件或天气预警能力
- 增强城市排序、拖拽和分组管理

## 数据来源

- QWeather / 和风天气
- `QWeather_Public_Android_V5.2.2.jar`

## 这个项目适合用来做什么

- 作为 Jetpack Compose 学习项目
- 作为 Android 课程设计或期末大作业
- 作为 MVVM / Clean Architecture 的练习项目
- 作为 GitHub 上展示移动端工程能力的作品集项目

## 致谢

我在这个项目里使用了 Jetpack Compose、Android Jetpack 生态和和风天气提供的能力。它们让我可以把更多精力放在产品结构、界面表达和工程实践本身。
