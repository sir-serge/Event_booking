<template>
  <section class="grid gap-8 lg:grid-cols-[0.95fr_1.05fr]">
    <EventForm :submitting="store.submitting" @submit="createEvent" />

    <article class="glass rounded-[2rem] p-8 shadow-glow">
      <p class="text-xs uppercase tracking-[0.35em] text-gray-400">Operations</p>
      <h2 class="mt-3 text-3xl font-semibold text-white">Manage the event catalog</h2>
      <p class="mt-4 text-gray-300">
        Staff can publish events with seat limits, and the registration API will block students
        once the seats are taken.
      </p>

      <dl class="mt-8 grid gap-4 sm:grid-cols-2">
        <div class="rounded-2xl bg-white/5 p-4">
          <dt class="text-sm text-gray-500">Endpoint</dt>
          <dd class="mt-2 font-semibold text-white">POST /api/event</dd>
        </div>
        <div class="rounded-2xl bg-white/5 p-4">
          <dt class="text-sm text-gray-500">Guardrail</dt>
          <dd class="mt-2 font-semibold text-white">No overbooking</dd>
        </div>
      </dl>

      <div class="mt-8 space-y-4">
        <EventCard v-for="event in store.events" :key="event.id" :event="event" />
      </div>
    </article>
  </section>
</template>

<script setup>
import { onMounted } from 'vue'
import { useEventStore } from '../stores/eventStore'
import EventForm from '../components/EventForm.vue'
import EventCard from '../components/EventCard.vue'

const store = useEventStore()

onMounted(() => {
  if (!store.events.length) {
    store.loadEvents()
  }
})

function createEvent(payload) {
  store.createEvent(payload)
}
</script>
