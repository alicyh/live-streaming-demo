<template>
  <div class="live-player">
    <h2>直播观看</h2>
    <video ref="video" controls class="video-element"></video>
    <div class="controls">
      <input v-model="streamUrl" placeholder="输入直播地址 (FLV)" style="width: 400px;" />
      <button @click="loadStream">加载</button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import flvjs from 'flv.js'

const video = ref(null)
const streamUrl = ref('http://localhost:8080/live/stream.flv')
let flvPlayer = null

const loadStream = () => {
  if (flvjs.isSupported()) {
    if (flvPlayer) {
      flvPlayer.pause()
      flvPlayer.unload()
      flvPlayer.detachMediaElement()
      flvPlayer.destroy()
    }
    
    flvPlayer = flvjs.createPlayer({
      type: 'flv',
      url: streamUrl.value
    })
    
    flvPlayer.attachMediaElement(video.value)
    flvPlayer.load()
    flvPlayer.play().catch(err => {
      console.log('Autoplay blocked or stream error:', err)
    })
  }
}

onMounted(() => {
  loadStream()
})

onUnmounted(() => {
  if (flvPlayer) {
    flvPlayer.destroy()
  }
})
</script>

<style scoped>
.live-player {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
}
.video-element {
  width: 800px;
  max-width: 100%;
  background: #000;
  border-radius: 8px;
}
.controls {
  margin-top: 20px;
}
input {
  padding: 8px;
  margin-right: 10px;
}
button {
  padding: 8px 16px;
  cursor: pointer;
}
</style>
