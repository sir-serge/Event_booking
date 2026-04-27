<template>
  <div class="min-h-screen">
    <AppShell />
    <section
      v-if="store.error || store.success"
      class="mx-auto w-full max-w-7xl px-4 pt-6 sm:px-6 lg:px-8"
    >
      <div
        class="rounded-2xl border px-4 py-3 text-sm"
        :class="store.error
          ? 'border-rose-400/30 bg-rose-400/10 text-rose-200'
          : 'border-emerald-400/30 bg-emerald-400/10 text-emerald-200'"
      >
        {{ store.error || store.success }}
      </div>
    </section>
    <main class="mx-auto w-full max-w-7xl px-4 pb-16 pt-8 sm:px-6 lg:px-8">
      <HomeView />
    </main>
  </div>
</template>

<script setup>
import AppShell from './components/AppShell.vue'
import HomeView from './views/HomeView.vue'
import { useEventStore } from './stores/eventStore'

const store = useEventStore()
</script>
