<script setup lang="ts">

</script>

<template>
<!--  路由出口 类似于 html中的 iframe-->
  <router-view></router-view>
</template>
<!--
    scoped 私有化
           加上后 下面定义的样式只在本组件中生效
-->
<style >
 html,body,#app{
   height: 100%;
   margin: 0;
 }
</style>
