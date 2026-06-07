<script setup>
import LiveAdmin from './components/LiveAdmin.vue'
</script>

<template>
  <div id="app">
    <header>
      <h1>直播管理后台</h1>
    </header>
    <main>
      <LiveAdmin />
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
