<script setup>
import LivePlayer from './components/LivePlayer.vue'
</script>

<template>
  <div id="app">
    <header>
      <h1>极简直播平台</h1>
    </header>
    <main>
      <LivePlayer />
    </main>
  </div>
</template>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  margin-top: 60px;
}
header h1 {
  color: #42b983;
}
</style>
