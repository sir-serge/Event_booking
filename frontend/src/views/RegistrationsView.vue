<template>
  <section class="grid gap-8">
    <article class="glass rounded-[2rem] p-8 shadow-glow">
      <p class="text-xs uppercase tracking-[0.35em] text-gray-400">Registrations</p>
      <h2 class="mt-3 text-3xl font-semibold text-white">Who joined which event</h2>
      <p class="mt-4 text-gray-300">
        This view reads from <code>/api/registration</code> and shows the combined student and
        event details returned by the backend.
      </p>
    </article>

    <RegistrationTable :registrations="store.registrations" />
    <div v-if="!store.registrations.length" class="glass rounded-3xl p-6 text-gray-300">
      No registrations yet.
    </div>
  </section>
</template>

<script setup>
import { onMounted } from 'vue'
import { useEventStore } from '../stores/eventStore'
import RegistrationTable from '../components/RegistrationTable.vue'

const store = useEventStore()

onMounted(() => {
  if (!store.registrations.length) {
    store.loadRegistrations()
  }
})
</script>
