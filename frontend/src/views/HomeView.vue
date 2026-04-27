<template>
  <section class="grid gap-8 lg:grid-cols-[1.2fr_0.8fr]">
    <article class="glass rounded-[2rem] p-8 shadow-glow">
      <p class="text-xs uppercase tracking-[0.35em] text-gray-400">AUCA Campus</p>
      <h2 class="mt-4 max-w-2xl text-4xl font-bold leading-tight text-white sm:text-5xl">
        See campus events and register before seats run out.
      </h2>
      <p class="mt-5 max-w-2xl text-base leading-7 text-gray-300">
        Students can browse current events, check remaining seats, and join directly through the
        Spring Boot REST API.
      </p>

      <dl class="mt-8 grid gap-4 sm:grid-cols-3">
        <div class="rounded-2xl bg-white/5 p-4">
          <dt class="text-sm text-gray-500">Events</dt>
          <dd class="mt-2 text-2xl font-semibold text-white">{{ store.events.length }}</dd>
        </div>
        <div class="rounded-2xl bg-white/5 p-4">
          <dt class="text-sm text-gray-500">Available</dt>
          <dd class="mt-2 text-2xl font-semibold text-white">{{ store.availableEvents.length }}</dd>
        </div>
        <div class="rounded-2xl bg-white/5 p-4">
          <dt class="text-sm text-gray-500">Seats left</dt>
          <dd class="mt-2 text-2xl font-semibold text-white">
            {{ store.availableEvents.reduce((total, event) => total + Number(event.availableSeats ?? 0), 0) }}
          </dd>
        </div>
      </dl>
    </article>

    <RegistrationForm :events="store.availableEvents" :submitting="store.submitting" @submit="register" />
  </section>

  <section class="mt-10">
    <div class="mb-6">
      <p class="text-xs uppercase tracking-[0.35em] text-gray-400">Live events</p>
      <h2 class="mt-2 text-2xl font-semibold text-white">All available events</h2>
    </div>

    <div class="grid gap-5 md:grid-cols-2 xl:grid-cols-3">
      <EventCard v-for="event in store.events" :key="event.id" :event="event" />
      <div v-if="!store.events.length" class="glass rounded-3xl p-6 text-gray-300">
        No events have been published yet.
      </div>
    </div>
  </section>

  <section class="mt-12">
    <div class="mb-6">
      <p class="text-xs uppercase tracking-[0.35em] text-gray-400">Your bookings</p>
      <h2 class="mt-2 text-2xl font-semibold text-white">Registered events</h2>
    </div>

    <div class="grid gap-5 md:grid-cols-2 xl:grid-cols-3">
      <article
        v-for="registration in store.registrations"
        :key="registration.id"
        class="glass rounded-3xl p-5 shadow-glow"
      >
        <div class="flex items-start justify-between gap-4">
          <div>
            <p class="text-xs uppercase tracking-[0.3em] text-gray-400">Registration</p>
            <h3 class="mt-2 text-xl font-semibold text-white">{{ registration.eventTitle }}</h3>
          </div>
          <span class="rounded-full bg-white/10 px-3 py-1 text-xs text-white">
            {{ formatShortDate(registration.registrationDate) }}
          </span>
        </div>

        <dl class="mt-4 grid gap-3 text-sm text-gray-300">
          <div class="flex items-center justify-between gap-3">
            <dt class="text-gray-500">Registration ID</dt>
            <dd class="text-right font-medium text-gray-100">{{ registration.id }}</dd>
          </div>
          <div class="flex items-center justify-between gap-3">
            <dt class="text-gray-500">Student Name</dt>
            <dd class="text-right font-medium text-gray-100">{{ registration.studentName }}</dd>
          </div>
          <div class="flex items-center justify-between gap-3">
            <dt class="text-gray-500">Student Number</dt>
            <dd class="text-right font-medium text-gray-100">{{ registration.studentNumber }}</dd>
          </div>
          <div class="flex items-center justify-between gap-3">
            <dt class="text-gray-500">Event</dt>
            <dd class="text-right font-medium text-gray-100">{{ registration.eventLocation }}</dd>
          </div>
          <div class="flex items-center justify-between gap-3">
            <dt class="text-gray-500">Event Date</dt>
            <dd class="text-right font-medium text-gray-100">{{ formatDate(registration.eventDate) }}</dd>
          </div>
          <div class="flex items-center justify-between gap-3">
            <dt class="text-gray-500">Event ID</dt>
            <dd class="text-right font-medium text-gray-100">{{ registration.eventId }}</dd>
          </div>
        </dl>
      </article>
      <div v-if="!store.registrations.length" class="glass rounded-3xl p-6 text-gray-300">
        No registrations yet. Register for an event to see it here.
      </div>
    </div>
  </section>
</template>

<script setup>
import { onMounted } from 'vue'
import { useEventStore } from '../stores/eventStore'
import EventCard from '../components/EventCard.vue'
import RegistrationForm from '../components/RegistrationForm.vue'

const store = useEventStore()

onMounted(() => {
  if (!store.events.length || !store.registrations.length) {
    store.loadDashboard()
  }
})

function register(payload) {
  store.registerStudent(payload)
}

function formatDate(value) {
  if (!value) {
    return 'TBA'
  }

  return new Intl.DateTimeFormat('en-US', {
    dateStyle: 'medium',
    timeStyle: 'short',
  }).format(new Date(value))
}

function formatShortDate(value) {
  if (!value) {
    return 'New'
  }

  return new Intl.DateTimeFormat('en-US', {
    month: 'short',
    day: 'numeric',
  }).format(new Date(value))
}
</script>
