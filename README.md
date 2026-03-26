# Weather

> 一个基于 Jetpack Compose 构建的 Android 天气应用，强调完整工程化实践、清晰架构分层与舒适的界面体验。

## 项目简介

Weather 是一个 Android 原生天气应用项目，围绕“从接口接入到完整产品体验”的目标进行设计与实现。项目不仅完成了天气查询本身，还补齐了城市管理、定位识别、本地缓存、偏好持久化、主题切换、多语言适配等一套完整应用常见能力。

这个项目适合作为：

- Jetpack Compose 学习项目
- Android 课程设计或期末大作业
- MVVM / Clean Architecture 架构练习项目
- GitHub 作品集中的移动端展示项目

## 项目亮点

- 使用 `Jetpack Compose` 完成整套 UI 构建，页面结构清晰，组件复用度高
- 采用 `data / domain / presentation` 分层设计，职责边界明确
- 集成和风天气接口，支持实时天气、7 日预报、24 小时预报、空气质量、生活指数
- 支持定位识别当前城市，并自动同步到本地城市列表
- 使用 `Room` 做城市与天气缓存，提升弱网下可用性
- 使用 `DataStore` 保存主题、语言、温度单位、当前城市等用户偏好
- 支持中英文切换、深色模式、季节主题、动态背景装饰
- 使用 `Hilt` 进行依赖注入，降低模块耦合
- 预留 `WorkManager` 背景刷新能力，方便后续扩展天气提醒

## 功能清单

| 模块 | 已实现内容 |
| --- | --- |
| 当前天气 | 当前温度、体感温度、湿度、风速、气压、天气状态、高亮指标 |
| 预报中心 | 每日预报、逐小时预报、空气质量、生活指数四类信息 |
| 城市管理 | 城市保存、删除、切换当前城市 |
| 城市搜索 | 搜索城市并写入本地数据库 |
| 定位能力 | 获取当前位置并识别为当前城市 |
| 个性化设置 | 语言切换、温度单位切换、深色模式、主题样式、动态装饰 |
| 本地存储 | 城市列表缓存、天气缓存、偏好持久化 |

## 页面预览

当前仓库里还没有正式截图，推荐你后续把截图放到 `docs/screenshots/` 目录。下面这个展示区已经按 GitHub 常见样式预留好了，补图后可以直接生效。

```md
## 页面预览

### 首页 / 当前天气
![首页截图](docs/screenshots/home.png)

### 预报页
![预报页截图](docs/screenshots/forecast.png)

### 城市管理页
![城市页截图](docs/screenshots/cities.png)

### 设置页
![设置页截图](docs/screenshots/settings.png)

### 主题对比
![主题对比图](docs/screenshots/themes.png)
```

建议至少准备这几张图：

- 首页当前天气页
- 预报页四个 Tab 中最有代表性的 1 到 2 张
- 城市管理页
- 城市搜索页
- 设置页
- 深色模式或四季主题对比图

## 技术栈

### 开发语言与平台

- Kotlin
- Android SDK
- Java 17
- `minSdk 26`
- `targetSdk 35`

### UI 层

- Jetpack Compose
- Material 3
- Navigation Compose

### 架构与状态管理

- MVVM
- Clean Architecture 思路
- ViewModel
- Flow / StateFlow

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

### 第三方服务

- QWeather / 和风天气 API
- `QWeather_Public_Android_V5.2.2.jar`

## 项目架构

项目整体采用分层结构：

```text
app/src/main/java/com/example/weatherapp
├── data
│   ├── local
│   ├── remote
│   ├── mapper
│   └── repository/impl
├── di
├── domain
│   ├── model
│   ├── repository
│   └── usecase
└── presentation
    ├── navigation
    ├── theme
    ├── ui
    └── localization
```

### 分层职责

#### `data`

- 负责网络请求、本地数据库、DataStore、定位、逆地理编码
- 提供 Repository 的具体实现
- 完成 DTO、Entity、Domain Model 之间的映射转换

#### `domain`

- 定义核心业务模型，如 `City`、`Weather`
- 抽象 Repository 接口
- 将业务操作组织为 UseCase，降低 UI 与数据层耦合

#### `presentation`

- 负责 Compose 页面、导航、主题、状态管理和页面交互
- 由 ViewModel 协调 UseCase / Repository，并输出 UI State

### 数据流转

```text
Compose UI
  -> ViewModel
  -> UseCase
  -> Repository
  -> Remote API / Room / DataStore
  -> StateFlow
  -> Compose 重组渲染
```

## 核心设计点

### 1. 网络请求与本地缓存协同

- 当前天气和每日预报优先复用本地缓存
- 当缓存有效时优先展示本地数据，减少无意义网络请求
- 网络失败时尽量回退到缓存结果，提升弱网体验

### 2. 定位驱动的城市识别

- 应用启动后会尝试申请定位权限
- 获取经纬度后进行逆地理编码
- 若该城市未保存，则自动加入城市列表并设为当前城市

### 3. 主题系统与视觉体验

- 支持默认主题、自动季节主题、春夏秋冬手动主题
- 支持动态装饰背景，强化页面氛围感
- 设置页本身也使用了较完整的主题预览与切换交互

### 4. 多语言与用户偏好持久化

- 使用 `DataStore` 持久保存语言、主题、温度单位等设置
- 支持中英文切换
- 偏好在应用重启后仍可保留

## 目录结构

```text
weather
├── app
│   ├── src/main/java/com/example/weatherapp
│   │   ├── data
│   │   ├── di
│   │   ├── domain
│   │   └── presentation
│   ├── src/main/res
│   └── build.gradle.kts
├── gradle
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties.example
├── README.md
├── 需求分析.md
├── 项目架构规划.md
└── 四级主题升级.md
```

## 快速开始

### 1. 环境要求

- Android Studio 较新稳定版
- JDK 17
- Android SDK 35

### 2. 配置天气接口

项目使用和风天气接口，需要先准备自己的 API Host 与 Token。

复制 `gradle.properties.example` 的内容到本地 `gradle.properties`，并填入你的配置：

```properties
WEATHER_API_HOST=your_api_host_here
WEATHER_API_TOKEN=your_api_token_here
```

补充说明：

- `WEATHER_API_HOST` 需要填写和风天气控制台分配的专属 Host
- `WEATHER_API_TOKEN` 或 `WEATHER_API_KEY` 至少配置一个
- 请勿将真实密钥提交到 GitHub

### 3. 运行项目

```bash
./gradlew assembleDebug
```

也可以直接使用 Android Studio 打开项目并运行 `app` 模块。

## 学习建议

如果你想把这个项目当作学习样例，推荐按下面顺序阅读。

### 路线 1：先看应用入口

1. 从 `MainActivity` 看应用启动流程、权限申请和主题注入
2. 阅读 `presentation/navigation` 了解页面结构
3. 阅读 `presentation/ui` 了解界面模块划分

### 路线 2：再看业务抽象

1. 阅读 `domain/model` 了解核心数据模型
2. 阅读 `domain/repository` 看接口抽象
3. 阅读 `domain/usecase` 理解业务动作如何被拆分

### 路线 3：最后看数据落地

1. 阅读 `data/remote` 学习接口封装方式
2. 阅读 `data/local` 学习 Room 与 DataStore 的配合
3. 阅读 `data/repository/impl` 理解缓存、网络、偏好的整合逻辑
4. 阅读 `di` 理解 Hilt 的依赖注入方式

### 路线 4：重点研究界面表达

1. 当前天气页：看首页布局与高亮卡片
2. 预报页：看图表绘制、多 Tab 结构与滚动布局
3. 设置页：看主题系统、语言切换与偏好持久化

## 适合在 GitHub 里补充的内容

如果你想把这个仓库进一步打磨成展示型项目，建议继续补这些内容：

- 项目背景：说明这是课程设计、练手项目还是作品集项目
- 页面截图：这是最直接提升仓库观感的一项
- Release 包下载：后续可以在 GitHub Releases 中上传 APK
- License：公开仓库建议补充开源许可证
- Roadmap：告诉别人你后续还想做什么

## 可继续优化的方向

- 增加单元测试、Repository 测试、ViewModel 测试
- 增加 Compose UI Test
- 完善中文字符串资源编码与一致性
- 增强天气图标与真实天气状态映射
- 完善后台刷新与通知提醒能力
- 增加桌面小组件或天气预警推送
- 增加城市排序、拖拽和分组管理

## 数据来源

- 天气数据来源：QWeather / 和风天气

## 适用场景

- Android 课程设计
- Jetpack Compose 学习项目
- 个人作品集展示
- 求职时展示移动端工程能力

## 致谢

感谢 Jetpack Compose、Android Jetpack 生态以及和风天气开放能力，为这个项目提供了完整的工程实践基础。
