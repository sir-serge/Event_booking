<template>
  <form class="glass rounded-3xl p-6 shadow-glow" @submit.prevent="submitEvent">
    <div class="flex items-center justify-between gap-4">
      <div>
        <p class="text-xs uppercase tracking-[0.3em] text-gray-400">Organizer</p>
        <h2 class="mt-2 text-2xl font-semibold text-white">Create campus event</h2>
      </div>
      <span class="rounded-full bg-white/5 px-3 py-1 text-xs text-gray-300">POST /api/event</span>
    </div>

    <fieldset class="mt-6 grid gap-4">
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Title</span>
        <input v-model.trim="form.title" class="input" placeholder="AUCA Leadership Summit" required />
      </label>
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Location</span>
        <input v-model.trim="form.location" class="input" placeholder="Main Hall" required />
      </label>
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Date and time</span>
        <input v-model="form.date" class="input" type="datetime-local" required />
      </label>
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Available seats</span>
        <input v-model.number="form.availableSeats" class="input" type="number" min="0" required />
      </label>
    </fieldset>

    <button
      class="mt-6 inline-flex w-full items-center justify-center rounded-2xl bg-white px-4 py-3 font-semibold text-black transition hover:bg-gray-100 disabled:cursor-not-allowed disabled:opacity-50"
      :disabled="submitting"
      type="submit"
    >
      {{ submitting ? 'Creating...' : 'Publish event' }}
    </button>
  </form>
</template>

<script setup>
import { reactive } from 'vue'

const props = defineProps({
  submitting: Boolean,
})

const emit = defineEmits(['submit'])

const form = reactive({
  title: '',
  location: '',
  date: '',
  availableSeats: 1,
})

function submitEvent() {
  emit('submit', {
    title: form.title,
    location: form.location,
    date: form.date ? new Date(form.date).toISOString().slice(0, 19) : null,
    availableSeats: Number(form.availableSeats),
  })
  form.title = ''
  form.location = ''
  form.date = ''
  form.availableSeats = 1
}
</script>
