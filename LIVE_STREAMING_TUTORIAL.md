# 简易直播系统（Live Streaming System）开发教程

本教程将指导你如何运行和使用基于 **SRS (Simple Realtime Server)**、**Spring Boot**、**Vue 3** 的直播系统自。

## 1. 系统架构

* **live-server (SRS)**: 媒体服务器，负责接收 RTMP 推流并提供 HTTP-FLV/WebRTC 拉流服务。
* **live-backend**: 后端服务（Spring Boot），负责用户管理、直播房间管理、流状态管理等业务逻辑。
* **live-web**: 用户端（Vue 3 + TS），观众查看直播列表并观看视频。
* **live-admin**: 管理端（Vue 3 + JS），主播或管理员管理直播内容。

---

## 2. 环境准备

在开始之前，请确保你的开发环境已安装以下工具：

* **Docker Desktop**: 用于运行 SRS 媒体服务器和 MySQL 数据库。
* **Node.js (v16+)**: 用于运行前端项目。
* **JDK 17 + Maven**: 用于构建后端 Java 项目。
* **FFmpeg**: 用于本地命令行推流测试（可选，若使用网页端推流则不需要）。

---

## 3. 快速启动指南

### 步骤 A：启动媒体服务器 (live-server)

进入 `live-server` 目录并启动 Docker 容器：

```bash
cd live-server
docker-compose up -d
```
* **RTMP 端口**: 1935 (推流用)
* **HTTP 端口**: 8080 (控制台及拉流用)
* **API 端口**: 1985 (SRS API)

### 步骤 B：启动后端服务 (live-backend)

1. **数据库准备**: 确保已启动 MySQL，并创建名为 `live_db` 的数据库，执行相关的 SQL 初始化脚本。
2. **修改配置**: 在 `src/main/resources/application.yml` 中配置你的数据库连接。
3. **启动**:
```bash
cd live-backend
mvn spring-boot:run
```

### 步骤 C：启动管理端 (live-admin)

```bash
cd live-admin
npm install
npm run dev
```
访问：`http://localhost:5173` (具体取决于 Vite 输出)

### 步骤 D：启动用户端 (live-web)

```bash
cd live-web
npm install
npm run dev
```
访问：`http://localhost:5174`

---

## 4. 如何进行直播推流

### 方法 1：使用 FFmpeg 命令行推流（推荐测试用）

如果你想直接推送本地摄像头画面：

1. **查看设备名称**:
```bash
ffmpeg -list_devices true -f dshow -i dummy
```
2. **执行推流命令**:
```bash
# 假设摄像头名为 "Integrated Camera"，推流地址为 live/test
ffmpeg -f dshow -i video="Integrated Camera" -vcodec libx264 -preset ultrafast -tune zerolatency -f flv rtmp://localhost/live/test
```

### 方法 2：使用 OBS Studio (专业推流)

1. 在 OBS 中点击 **设置 -> 推流**。
2. **服务**: 自定义。
3. **服务器**: `rtmp://localhost/live`
4. **推流码**: `test` (可自定义)

---

## 5. 如何观看直播

1. 打开 **live-web** 前端页面。
2. 系统会自动连接到 SRS 获取流列表，或者手动输入流地址。
3. 播放地址通常为：
* **HTTP-FLV**: `http://localhost:8080/live/test.flv`
* **WebRTC**: `webrtc://localhost/live/test`

---

## 6. 常见问题排查 (FAQ)

* **无法加载视频流?**
* 检查 Docker 容器 `srs` 是否正在运行。
* 检查防火墙是否放行了 1935, 8080 端口。
* 如果是跨域问题，请检查 `live-server` 的配置文件中是否允许跨域。
* **后端连接数据库失败?**
* 检查 `live-backend` 中的 `application.yml` 中的数据库用户名和密码是否正确。
