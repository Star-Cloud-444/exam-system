<template>
  <div class="layout-view">
    <router-view />
  </div>
</template>

<script>
export default {
  name: 'Layout'
}
</script>

<style scoped>
.layout-view {
  min-height: 100vh;
}
</style>
