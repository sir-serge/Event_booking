<template>
  <section class="grid gap-8 lg:grid-cols-[1fr_0.9fr]">
    <article class="glass rounded-[2rem] p-8 shadow-glow">
      <p class="text-xs uppercase tracking-[0.35em] text-gray-400">Events</p>
      <h2 class="mt-3 text-3xl font-semibold text-white">All campus events</h2>
      <p class="mt-4 text-gray-300">
        Browse every event that the backend returns from <code>/api/event</code>.
      </p>

      <div class="mt-8 grid gap-5 md:grid-cols-2">
        <EventCard v-for="event in store.events" :key="event.id" :event="event" />
        <div v-if="!store.events.length" class="rounded-3xl border border-dashed border-white/15 p-8 text-gray-300">
          No events are available yet.
        </div>
      </div>
    </article>

    <RegistrationForm :events="store.availableEvents" :submitting="store.submitting" @submit="register" />
  </section>
</template>

<script setup>
import { onMounted } from 'vue'
import { useEventStore } from '../stores/eventStore'
import EventCard from '../components/EventCard.vue'
import RegistrationForm from '../components/RegistrationForm.vue'

const store = useEventStore()

onMounted(() => {
  if (!store.events.length) {
    store.loadEvents()
  }
})

function register(payload) {
  store.registerStudent(payload)
}
</script>
