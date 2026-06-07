<template>
  <div class="live-admin">
    <h2>直播管理后台</h2>
    
    <div class="create-form">
      <h3>创建直播间</h3>
      <input v-model="newRoom.title" placeholder="直播间标题" />
      <input v-model="newRoom.streamKey" placeholder="推流 Key (如: stream)" />
      <button @click="createRoom">创建</button>
    </div>

    <div class="room-list">
      <h3>直播间列表</h3>
      <table border="1" cellpadding="10" style="width: 100%; border-collapse: collapse;">
        <thead>
          <tr>
            <th>ID</th>
            <th>标题</th>
            <th>推流 Key</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="room in rooms" :key="room.id">
            <td>{{ room.id }}</td>
            <td>{{ room.title }}</td>
            <td>{{ room.streamKey }}</td>
            <td>{{ room.status === 1 ? '正在直播' : '离线' }}</td>
            <td>
              <button @click="viewRoom(room)">查看推流地址</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="selectedRoom" class="modal">
      <div class="modal-content">
        <h3>推流信息: {{ selectedRoom.title }}</h3>
        <p><strong>服务器地址:</strong> rtmp://localhost/live</p>
        <p><strong>串流密钥:</strong> {{ selectedRoom.streamKey }}</p>
        <button @click="selectedRoom = null">关闭</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const rooms = ref([])
const newRoom = ref({ title: '', streamKey: 'stream', userId: 1, status: 0 })
const selectedRoom = ref(null)

const API_BASE = 'http://localhost:8080/live'

const fetchRooms = async () => {
  try {
    const res = await axios.get(`${API_BASE}/list`)
    rooms.value = res.data
  } catch (err) {
    console.error('Failed to fetch rooms:', err)
  }
}

const createRoom = async () => {
  if (!newRoom.value.title) return alert('请输入标题')
  try {
    await axios.post(`${API_BASE}/create`, newRoom.value)
    newRoom.value.title = ''
    fetchRooms()
  } catch (err) {
    console.error('Failed to create room:', err)
  }
}

const viewRoom = (room) => {
  selectedRoom.value = room
}

onMounted(() => {
  fetchRooms()
})
</script>

<style scoped>
.live-admin {
  padding: 20px;
  max-width: 1000px;
  margin: 0 auto;
}
.create-form {
  margin-bottom: 30px;
  padding: 20px;
  background: #f4f4f4;
  border-radius: 8px;
}
.create-form input {
  padding: 8px;
  margin-right: 10px;
}
.modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0,0,0,0.5);
  display: flex;
  justify-content: center;
  align-items: center;
}
.modal-content {
  background: white;
  padding: 30px;
  border-radius: 8px;
}
</style>
