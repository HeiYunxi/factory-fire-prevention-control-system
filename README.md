<div align="center">

[**English**](#english) &nbsp;|&nbsp; [**中文**](#chinese)

</div>

---

<h1 id="english" align="center">Factory Fire Prevention &amp; Control System</h1>

<p align="center"><strong>Spring Boot + Vue 3 platform with YOLOv5 ONNX inference for real-time flame &amp; smoke detection, area/device management, inspection tracking, and data visualization.</strong></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-orange?logo=openjdk" alt="Java">
  <img src="https://img.shields.io/badge/Spring%20Boot-2.6.13-6DB33F?logo=springboot" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Vue-3.5-42b883?logo=vuedotjs" alt="Vue">
  <img src="https://img.shields.io/badge/Vite-6-646CFF?logo=vite" alt="Vite">
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/ONNX%20Runtime-1.16-7c3aed" alt="ONNX Runtime">
</p>

---

## Project Overview

A full-stack factory fire prevention & control system built as a graduation project. Users upload images through the web UI; the backend runs YOLOv5 ONNX inference to detect flame and smoke, draws bounding boxes with OpenCV, and returns annotated results. The platform also provides RBAC user management, factory area / device management, inspection logging, news publishing, and an ECharts dashboard.

> **Core idea:** Put AI fire detection directly into the daily management workflow — upload, detect, record, visualize — all in one system.

**Stack:** Spring Boot · MyBatis · MySQL · ONNX Runtime · OpenCV · Vue 3 · Vite · Element Plus · ECharts

---

## Key Features

| # | Feature | Description |
|---|---------|-------------|
| 01 | **Fire & smoke detection** | Upload image → YOLOv5 ONNX inference → annotated result with bounding boxes, fire/smoke counts |
| 02 | **User management** | Registration, login, RBAC roles (admin / area manager / news author / visitor), permission-based menus |
| 03 | **Area management** | Factory area CRUD, manager assignment, per-area device listing |
| 04 | **Device management** | Device CRUD, device type management, device-area binding, enable/disable status |
| 05 | **Inspection tracking** | Daily inspection logs, fault registration, repair confirmation, expiration alerts |
| 06 | **News & announcements** | Rich-text editor (WangEditor), cover image upload, publish/draft workflow |
| 07 | **Data visualization** | ECharts dashboard — user statistics, device distribution, detection trends |
| 08 | **File management** | Avatar, news image, detection image, and result image upload with static resource mapping |

---

## Tech Stack

| Layer | Technologies |
|-------|-------------|
| **Backend** | Java 8, Spring Boot 2.6.13, MyBatis 2.3.0, PageHelper 1.4.1 |
| **Database** | MySQL 8.0 (`fire_p&c_system`) |
| **AI inference** | ONNX Runtime 1.16.1, OpenCV 4.7.0 (via `org.openpnp`) |
| **Auth** | JWT (java-jwt 3.14.0) + MD5 with salt |
| **Utilities** | Hutool 5.8.18, Fastjson 1.2.83 |
| **Frontend** | Vue 3.5, Vue Router 4, Vite 6, Sass |
| **UI components** | Element Plus 2.9, `@element-plus/icons-vue` |
| **Charts** | ECharts 5.6 |
| **Rich text** | WangEditor 5 (`@wangeditor/editor` + `editor-for-vue`) |
| **HTTP** | Axios 1.7 |

---

## Architecture

```
┌──────────────────────────────────────────────────────────┐
│  Frontend (Vue 3 + Vite)                                 │
│  /entrance  /home  /dataView  /area  /device             │
│  /detect  /news  /user  /role  /menu                     │
└─────────────────────────┬────────────────────────────────┘
                          │ Axios → /api (Vite proxy → :8080)
┌─────────────────────────▼────────────────────────────────┐
│  Spring Boot (:8080)                                     │
│  ├── UserController · AreaController · DeviceController  │
│  ├── DetectController · CheckController · NewsController │
│  ├── RoleController · MenuController · FileController    │
│  └── DataViewController                                  │
└────────┬──────────────────┬──────────────────┬───────────┘
         │                  │                  │
  ┌──────▼──────┐   ┌───────▼───────┐  ┌──────▼──────────┐
  │  MySQL      │   │  ONNX Runtime │  │  File System     │
  │  (RBAC,     │   │  + OpenCV     │  │  (uploads &      │
  │   business  │   │  fire/smoke   │  │   detection      │
  │   data)     │   │  inference    │  │   results)       │
  └─────────────┘   └───────────────┘  └──────────────────┘
```

**Data flow:** Frontend uploads image → `FileController` saves to disk → `DetectController` calls `Detector.detect()` → ONNX model runs inference → OpenCV draws bounding boxes → annotated image saved → result (counts, labels, image URL) returned to frontend → record persisted in MySQL.

---

## Detection Pipeline

```
Image upload
  → FileController.save()          — Store original image to Files/detectImg/
  → Detector.detect()              — Load ONNX model session
      ├─ LetterBox resize          — Pad image to model input size (640×640)
      ├─ Pixel normalization       — BGR→RGB, /255.0, CHW transpose
      ├─ OrtSession.run()          — ONNX Runtime forward pass
      ├─ Confidence filter         — Drop boxes below 0.35 threshold
      ├─ xywh → xyxy              — Convert box format
      └─ Non-Max Suppression       — IoU 0.45 deduplication
  → OpenCV annotate                — Draw rectangles + labels on original image
  → Save result                    — Write to Files/resultImg/{timestamp}.jpg
  → Return                         — fireNum, smokeNum, detection details, result image URL
  → Persist record                 — DetectController saves to MySQL
```

**Detection classes:** `fire`, `smoke` (YOLOv5 trained on fire/smoke dataset, exported to ONNX)

---

## Frontend Pages

| Route | Page |
|-------|------|
| `/entrance` | Login / registration portal |
| `/home` | Dashboard home |
| `/dataView` | Data visualization center (ECharts) |
| `/area/list` | Factory area management |
| `/area/detail` | Area detail with devices |
| `/area/myArea` | My assigned areas |
| `/device/list` | Device management |
| `/device/detail` | Device detail & inspection logs |
| `/device/myDevice` | My assigned devices |
| `/detect/list` | Detection records |
| `/detect/detail` | Detection result detail |
| `/detect/myDetect` | My detection records |
| `/news` | News portal (public feed) |
| `/news/list` | News management (CRUD) |
| `/news/editor` | Rich-text news editor |
| `/news/reader` | News reader page |
| `/user/list` | User management |
| `/user/detail` | User profile |
| `/role/list` | Role management |
| `/menu/list` | Menu / permission management |

---

## API Endpoints (summary)

| Module | Examples |
|--------|----------|
| **User** | `POST /user/signIn`, `/user/saveUserInfo`, `/user/list`, `/user/update`, `/user/delete` |
| **Role** | `POST /role/list`, `/role/saveRoleInfo`, `/role/update`, `/role/getUserByRole` |
| **Menu** | `GET /menu/getMenuAll`, `POST /menu/getRoleMenu`, `/menu/saveRoleMenu` |
| **Area** | `POST /area/list`, `/area/add`, `/area/update`, `/area/delete` |
| **Device** | `POST /device/add`, `/device/update`, `/device/getDeviceList`, `/device/getDeviceListByArea` |
| **Device Type** | `POST /deviceType/add`, `/deviceType/getTypeList` |
| **Detect** | `POST /detector/detect`, `/detector/list`, `/detector/detail` |
| **Check** | `POST /check/list`, `/check/logFix`, `/check/finishCheck`, `/check/logNextCheck` |
| **News** | `POST /news/getNewsList`, `/news/saveNewsInfo`, `/news/publishNews`, `/news/delete` |
| **Data** | `GET /data/getUserNum`, `/data/getBarData`, `/data/getPieData`, `/data/getLineData` |
| **Files** | `POST /Files/avatarUpload`, `/Files/imgUpload`, `/Files/detectUpload` |

---

## Project Structure

```
source/
├── back-end/                          # Spring Boot backend
│   ├── src/main/java/backend/
│   │   ├── config/                    # ODConfig (detection labels), WebConfig (CORS)
│   │   ├── controller/                # REST controllers (12 modules)
│   │   ├── detector/                  # Detector.java — ONNX inference engine
│   │   ├── entity/                    # Domain entities (User, Area, Device, Detect...)
│   │   ├── mapper/                    # MyBatis mapper interfaces
│   │   ├── service/                   # Service interfaces + impl/
│   │   └── utils/                     # TokenUtil, MD5Utils, LetterBox, Constant
│   ├── src/main/resources/
│   │   ├── application.properties.example  # Config template (safe to commit)
│   │   ├── application.properties     # Real config (gitignored, created from .example)
│   │   ├── mappers/                   # MyBatis XML (10 mapper files)
│   │   ├── models/                    # ONNX models (models.onnx, modelsF&S.onnx)
│   │   └── static/                    # Static resources
│   ├── images/                        # Test/sample images
│   ├── Files/                         # Runtime upload directory (gitignored)
│   │   ├── avatar/                    #   User avatars
│   │   ├── detectImg/                 #   Detection input images
│   │   ├── newsImg/                   #   News cover images
│   │   └── resultImg/                 #   Annotated detection results
│   └── pom.xml
├── front-end/                         # Vue 3 frontend
│   ├── src/
│   │   ├── api/api.js                 # All API endpoint definitions
│   │   ├── assets/                    # Images, styles, common JS
│   │   ├── components/                # Shared components (Container, dialogs)
│   │   ├── router/routes.js           # Vue Router config
│   │   ├── utils/                     # Axios instance, HTTP wrappers
│   │   └── views/                     # Page components (7 modules)
│   ├── public/
│   ├── package.json
│   └── vite.config.js
├── .gitignore
└── README.md
```

---

## Setup & Installation

### Prerequisites

- **JDK** 1.8+
- **Maven** 3.6+
- **Node.js** 16+
- **MySQL** 8.0+

### 1. Clone

```bash
git clone <repo-url>
cd source
```

### 2. Database setup

Create database `fire_p&c_system` in MySQL and import your schema SQL.

### 3. Backend configuration

Copy the example config and fill in your credentials:

```bash
cd back-end/src/main/resources
cp application.properties.example application.properties
```

Edit `application.properties` with your actual values:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fire_p&c_system?characterEncoding=utf-8&useSSL=false
spring.datasource.username=root
spring.datasource.password=YOUR_DATABASE_PASSWORD
```

Set JWT secret (read by `TokenUtil.java` via environment variable):

```bash
# Linux / macOS
export JWT_SECRET=your_strong_secret_here

# Windows (PowerShell)
$env:JWT_SECRET="your_strong_secret_here"
```

### 4. Start backend

```bash
cd back-end
mvn spring-boot:run
```

Backend runs at `http://localhost:8080`

### 5. Start frontend

```bash
cd front-end
npm install
npm run dev
```

Frontend runs at `http://localhost:3004`, with `/api` proxied to the backend.

### 6. Production build

```bash
cd front-end
npm run build
```

Output in `front-end/dist/` — deploy to Nginx or copy to backend `static/` directory.

---

## ONNX Models

Two pre-trained ONNX models are included in `back-end/src/main/resources/models/`:

| Model | Size | Description |
|-------|------|-------------|
| `models.onnx` | ~29 MB | Fire/smoke detection model (YOLOv5 export) |
| `modelsF&S.onnx` | ~32 MB | Enhanced fire & smoke detection model |

Models are trained with YOLOv5 and exported to ONNX format. Inference is performed via ONNX Runtime with OpenCV for pre/post-processing.

---

## Design Highlights

1. **End-to-end AI pipeline** — Image upload → ONNX inference → OpenCV annotation → result persistence, all in one request flow
2. **RBAC permission system** — Four user roles (admin / area manager / news author / visitor) with menu-level permission control
3. **Decoupled detection engine** — `Detector.java` encapsulates the full YOLOv5 ONNX inference pipeline (LetterBox, NMS, argmax) independently of business logic
4. **Full inspection lifecycle** — Daily check → fault registration → repair → expiration alert → completion tracking
5. **Data-driven dashboard** — ECharts visualizations for user growth, device distribution, and detection trends

---

<h1 id="chinese" align="center">工厂火灾防控系统</h1>

<p align="center"><strong>基于 Spring Boot + Vue 3 的工厂火灾防控管理平台，集成 YOLOv5 ONNX 模型实现火焰/烟雾智能检测，提供区域管理、设备管理、巡检记录、新闻公告和数据可视化等完整功能。</strong></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-orange?logo=openjdk" alt="Java">
  <img src="https://img.shields.io/badge/Spring%20Boot-2.6.13-6DB33F?logo=springboot" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Vue-3.5-42b883?logo=vuedotjs" alt="Vue">
  <img src="https://img.shields.io/badge/Vite-6-646CFF?logo=vite" alt="Vite">
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/ONNX%20Runtime-1.16-7c3aed" alt="ONNX Runtime">
</p>

---

## 项目概述

工厂火灾防控系统是本科毕业设计项目，采用前后端分离架构。用户通过 Web 界面上传图片，后端调用 YOLOv5 ONNX 模型进行火焰和烟雾检测，使用 OpenCV 绘制检测框并返回标注结果。平台同时提供 RBAC 用户管理、厂区/设备管理、巡检记录、新闻发布和 ECharts 数据可视化。

> **核心思路：** 将 AI 火灾检测融入日常管理流程——上传、检测、记录、可视化，一站式完成。

**技术栈：** Spring Boot · MyBatis · MySQL · ONNX Runtime · OpenCV · Vue 3 · Vite · Element Plus · ECharts

---

## 核心功能

| # | 功能 | 说明 |
|---|------|------|
| 01 | **火焰/烟雾检测** | 上传图片 → YOLOv5 ONNX 推理 → 返回带标注框的结果图，统计火焰/烟雾数量 |
| 02 | **用户管理** | 注册登录、RBAC 角色权限（管理员/厂区管理员/新闻作者/访客）、菜单级权限控制 |
| 03 | **区域管理** | 厂区 CRUD、区域负责人分配、按区域查看设备 |
| 04 | **设备管理** | 设备 CRUD、设备类型管理、设备-区域绑定、启用/停用状态 |
| 05 | **巡检管理** | 日常巡检记录、故障登记、修复确认、临期预警 |
| 06 | **新闻公告** | 富文本编辑（WangEditor）、封面图片上传、发布/草稿工作流 |
| 07 | **数据可视化** | ECharts 仪表盘——用户统计、设备分布、检测趋势 |
| 08 | **文件管理** | 头像、新闻图片、检测图片、检测结果图片上传与静态资源映射 |

---

## 技术栈

| 层次 | 技术 |
|------|------|
| **后端** | Java 8、Spring Boot 2.6.13、MyBatis 2.3.0、PageHelper 1.4.1 |
| **数据库** | MySQL 8.0（库名 `fire_p&c_system`） |
| **AI 推理** | ONNX Runtime 1.16.1、OpenCV 4.7.0（`org.openpnp`） |
| **认证** | JWT（java-jwt 3.14.0）+ MD5 盐值加密 |
| **工具库** | Hutool 5.8.18、Fastjson 1.2.83 |
| **前端** | Vue 3.5、Vue Router 4、Vite 6、Sass |
| **UI 组件** | Element Plus 2.9、`@element-plus/icons-vue` |
| **图表** | ECharts 5.6 |
| **富文本** | WangEditor 5（`@wangeditor/editor` + `editor-for-vue`） |
| **HTTP** | Axios 1.7 |

---

## 系统架构

```
┌──────────────────────────────────────────────────────────┐
│  前端 (Vue 3 + Vite)                                     │
│  /entrance  /home  /dataView  /area  /device             │
│  /detect  /news  /user  /role  /menu                     │
└─────────────────────────┬────────────────────────────────┘
                          │ Axios → /api (Vite 代理 → :8080)
┌─────────────────────────▼────────────────────────────────┐
│  Spring Boot (:8080)                                     │
│  ├── UserController · AreaController · DeviceController  │
│  ├── DetectController · CheckController · NewsController │
│  ├── RoleController · MenuController · FileController    │
│  └── DataViewController                                  │
└────────┬──────────────────┬──────────────────┬───────────┘
         │                  │                  │
  ┌──────▼──────┐   ┌───────▼───────┐  ┌──────▼──────────┐
  │  MySQL      │   │  ONNX Runtime │  │  文件系统         │
  │  (RBAC、    │   │  + OpenCV     │  │  (上传文件 &      │
  │   业务数据)  │   │  火焰/烟雾     │  │   检测结果)       │
  └─────────────┘   └───────────────┘  └──────────────────┘
```

**数据流：** 前端上传图片 → `FileController` 保存到磁盘 → `DetectController` 调用 `Detector.detect()` → ONNX 模型推理 → OpenCV 绘制检测框 → 标注结果图保存 → 返回结果（数量、标签、图片 URL）→ 检测记录写入 MySQL。

---

## 检测流程

```
图片上传
  → FileController.save()          — 原图保存到 Files/detectImg/
  → Detector.detect()              — 加载 ONNX 模型会话
      ├─ LetterBox 缩放            — 填充到模型输入尺寸 (640×640)
      ├─ 像素归一化                — BGR→RGB, /255.0, CHW 转置
      ├─ OrtSession.run()          — ONNX Runtime 前向推理
      ├─ 置信度过滤                — 丢弃低于 0.35 阈值的框
      ├─ xywh → xyxy              — 边界框格式转换
      └─ 非极大值抑制 (NMS)        — IoU 0.45 去重
  → OpenCV 标注                    — 在原图上绘制矩形框 + 标签
  → 保存结果                       — 写入 Files/resultImg/{timestamp}.jpg
  → 返回                           — 火焰数、烟雾数、检测详情、结果图 URL
  → 持久化记录                      — DetectController 写入 MySQL
```

**检测类别：** `fire`（火焰）、`smoke`（烟雾）（基于 YOLOv5 训练的火焰/烟雾数据集，导出为 ONNX 格式）

---

## 前端页面

| 路由 | 页面 |
|------|------|
| `/entrance` | 登录/注册入口 |
| `/home` | 首页面板 |
| `/dataView` | 数据可视化中心（ECharts） |
| `/area/list` | 厂区管理 |
| `/area/detail` | 厂区详情（含设备） |
| `/area/myArea` | 我的厂区 |
| `/device/list` | 设备管理 |
| `/device/detail` | 设备详情与巡检记录 |
| `/device/myDevice` | 我的设备 |
| `/detect/list` | 检测记录 |
| `/detect/detail` | 检测结果详情 |
| `/detect/myDetect` | 我的检测记录 |
| `/news` | 新闻门户（公开信息流） |
| `/news/list` | 新闻管理（CRUD） |
| `/news/editor` | 富文本新闻编辑器 |
| `/news/reader` | 新闻阅读页 |
| `/user/list` | 用户管理 |
| `/user/detail` | 用户详情 |
| `/role/list` | 角色管理 |
| `/menu/list` | 菜单/权限管理 |

---

## API 接口（摘要）

| 模块 | 示例 |
|------|------|
| **用户** | `POST /user/signIn`、`/user/saveUserInfo`、`/user/list`、`/user/update`、`/user/delete` |
| **角色** | `POST /role/list`、`/role/saveRoleInfo`、`/role/update`、`/role/getUserByRole` |
| **菜单** | `GET /menu/getMenuAll`、`POST /menu/getRoleMenu`、`/menu/saveRoleMenu` |
| **区域** | `POST /area/list`、`/area/add`、`/area/update`、`/area/delete` |
| **设备** | `POST /device/add`、`/device/update`、`/device/getDeviceList`、`/device/getDeviceListByArea` |
| **设备类型** | `POST /deviceType/add`、`/deviceType/getTypeList` |
| **检测** | `POST /detector/detect`、`/detector/list`、`/detector/detail` |
| **巡检** | `POST /check/list`、`/check/logFix`、`/check/finishCheck`、`/check/logNextCheck` |
| **新闻** | `POST /news/getNewsList`、`/news/saveNewsInfo`、`/news/publishNews`、`/news/delete` |
| **数据** | `GET /data/getUserNum`、`/data/getBarData`、`/data/getPieData`、`/data/getLineData` |
| **文件** | `POST /Files/avatarUpload`、`/Files/imgUpload`、`/Files/detectUpload` |

---

## 项目结构

```
source/
├── back-end/                          # Spring Boot 后端
│   ├── src/main/java/backend/
│   │   ├── config/                    # ODConfig（检测标签）、WebConfig（跨域）
│   │   ├── controller/                # REST 控制器（12 个模块）
│   │   ├── detector/                  # Detector.java — ONNX 推理引擎
│   │   ├── entity/                    # 领域实体（User、Area、Device、Detect…）
│   │   ├── mapper/                    # MyBatis Mapper 接口
│   │   ├── service/                   # Service 接口 + impl/
│   │   └── utils/                     # TokenUtil、MD5Utils、LetterBox、Constant
│   ├── src/main/resources/
│   │   ├── application.properties.example  # 配置模板（可提交）
│   │   ├── application.properties     # 实际配置（已 gitignore，从 .example 创建）
│   │   ├── mappers/                   # MyBatis XML（10 个映射文件）
│   │   ├── models/                    # ONNX 模型（models.onnx、modelsF&S.onnx）
│   │   └── static/                    # 静态资源
│   ├── images/                        # 测试/样例图片
│   ├── Files/                         # 运行时上传目录（已 gitignore）
│   │   ├── avatar/                    #   用户头像
│   │   ├── detectImg/                 #   检测输入图片
│   │   ├── newsImg/                   #   新闻封面图片
│   │   └── resultImg/                 #   标注后检测结果图
│   └── pom.xml
├── front-end/                         # Vue 3 前端
│   ├── src/
│   │   ├── api/api.js                 # 所有 API 接口定义
│   │   ├── assets/                    # 图片、样式、通用 JS
│   │   ├── components/                # 公共组件（Container、对话框）
│   │   ├── router/routes.js           # Vue Router 配置
│   │   ├── utils/                     # Axios 实例、HTTP 封装
│   │   └── views/                     # 页面组件（7 个模块）
│   ├── public/
│   ├── package.json
│   └── vite.config.js
├── .gitignore
└── README.md
```

---

## 安装与启动

### 环境要求

- **JDK** 1.8+
- **Maven** 3.6+
- **Node.js** 16+
- **MySQL** 8.0+

### 1. 克隆项目

```bash
git clone <repo-url>
cd source
```

### 2. 数据库配置

在 MySQL 中创建数据库 `fire_p&c_system`，导入项目 SQL 脚本。

### 3. 后端配置

复制示例配置并填入你的实际信息：

```bash
cd back-end/src/main/resources
cp application.properties.example application.properties
```

编辑 `application.properties`，替换占位符：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fire_p&c_system?characterEncoding=utf-8&useSSL=false
spring.datasource.username=root
spring.datasource.password=YOUR_DATABASE_PASSWORD
```

设置 JWT 密钥（`TokenUtil.java` 通过环境变量读取）：

```bash
# Linux / macOS
export JWT_SECRET=your_strong_secret_here

# Windows (PowerShell)
$env:JWT_SECRET="your_strong_secret_here"
```

### 4. 启动后端

```bash
cd back-end
mvn spring-boot:run
```

后端运行在 `http://localhost:8080`

### 5. 启动前端

```bash
cd front-end
npm install
npm run dev
```

前端运行在 `http://localhost:3004`，`/api` 自动代理到后端。

### 6. 生产构建

```bash
cd front-end
npm run build
```

构建产物在 `front-end/dist/`，可部署到 Nginx 或复制到后端 `static/` 目录。

---

## ONNX 模型说明

项目包含两个预训练 ONNX 模型（位于 `back-end/src/main/resources/models/`）：

| 模型 | 大小 | 说明 |
|------|------|------|
| `models.onnx` | ~29 MB | 火焰/烟雾检测模型（YOLOv5 导出） |
| `modelsF&S.onnx` | ~32 MB | 增强版火焰 & 烟雾检测模型 |

模型基于 YOLOv5 训练并导出为 ONNX 格式，使用 ONNX Runtime 推理，OpenCV 进行前/后处理。

---

## 设计亮点

1. **端到端 AI 流水线** — 图片上传 → ONNX 推理 → OpenCV 标注 → 结果持久化，一次请求完成
2. **RBAC 权限体系** — 四种用户角色（管理员/厂区管理员/新闻作者/访客），菜单级权限控制
3. **检测引擎解耦** — `Detector.java` 封装完整的 YOLOv5 ONNX 推理流程（LetterBox、NMS、argmax），与业务逻辑独立
4. **完整巡检生命周期** — 日常巡检 → 故障登记 → 修复 → 临期预警 → 完成确认
5. **数据驱动仪表盘** — ECharts 可视化用户增长、设备分布、检测趋势

---

<div align="center">

[**↑ 返回英文 ↑**](#english)

</div>
