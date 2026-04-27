<template>
  <article class="glass rounded-3xl p-5 shadow-glow">
    <div class="flex items-start justify-between gap-4">
      <div>
        <p class="text-xs uppercase tracking-[0.3em] text-gray-400">Event</p>
        <h3 class="mt-2 text-xl font-semibold text-white">{{ event.title }}</h3>
      </div>
      <span
        class="rounded-full px-3 py-1 text-xs font-semibold"
        :class="event.availableSeats > 0 ? 'bg-white/10 text-white' : 'bg-white/5 text-gray-400'"
      >
        {{ event.availableSeats }} seats left
      </span>
    </div>

    <dl class="mt-4 grid gap-3 text-sm text-gray-300">
      <div class="flex items-center justify-between gap-3">
        <dt class="text-gray-500">Location</dt>
        <dd class="text-right font-medium text-gray-100">{{ event.location }}</dd>
      </div>
      <div class="flex items-center justify-between gap-3">
        <dt class="text-gray-500">Date</dt>
        <dd class="text-right font-medium text-gray-100">{{ formatDate(event.date) }}</dd>
      </div>
    </dl>
  </article>
</template>

<script setup>
defineProps({
  event: {
    type: Object,
    required: true,
  },
})

function formatDate(value) {
  if (!value) {
    return 'TBA'
  }

  return new Intl.DateTimeFormat('en-US', {
    dateStyle: 'medium',
    timeStyle: 'short',
  }).format(new Date(value))
}
</script>
