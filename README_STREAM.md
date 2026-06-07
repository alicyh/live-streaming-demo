# FFmpeg 本地摄像头推流指南

在 Windows 上使用 FFmpeg 推送本地摄像头流，通常遵循以下步骤：

### 1. 列出本地多媒体设备
首先，你需要确定摄像头的名称：

```bash
ffmpeg -list_devices true -f dshow -i dummy
```

在输出结果中，找到 `DirectShow video devices` 部分，记下你的摄像头名称（例如 `"Integrated Camera"` 或 `"USB Video Device"`）。

### 2. 开始推流
假设你的摄像头名称是 `"Integrated Camera"`，推流地址是 `rtmp://localhost/live/mystream`，可以使用以下命令：

```bash
ffmpeg -f dshow -i video="Integrated Camera" -vcodec libx264 -preset ultrafast -tune zerolatency -f flv rtmp://localhost/live/mystream
```

#### 参数说明：
- `-f dshow`: 指定输入格式为 DirectShow (Windows 标准)。
- `-i video="Camera Name"`: 输入视频设备名称。
- `-vcodec libx264`: 使用 H.264 编码。
- `-preset ultrafast`: 编码预设，速度最快，延迟最低。
- `-tune zerolatency`: 针对零延迟进行优化。
- `-f flv`: 推流通常使用 FLV 封装格式。

### 3. 如果需要同时推送音频
先列出音频设备：
```bash
ffmpeg -list_devices true -f dshow -i dummy
```
找到 `DirectShow audio devices` 下的名称（例如 `"Microphone (Realtek Audio)"`）。

组合推流命令：
```bash
ffmpeg -f dshow -i video="Integrated Camera":audio="Microphone (Realtek Audio)" -vcodec libx264 -preset ultrafast -tune zerolatency -acodec aac -f flv rtmp://localhost/live/mystream
```

### 4. 其他平台参考
- **macOS (AVFoundation):**
  ```bash
  ffmpeg -f avfoundation -list_devices true -i ""
  ffmpeg -f avfoundation -i "0" -vcodec libx264 -f flv rtmp://localhost/live/mystream
  ```
- **Linux (V4L2):**
  ```bash
  ffmpeg -f v4l2 -i /dev/video0 -vcodec libx264 -f flv rtmp://localhost/live/mystream
  ```
