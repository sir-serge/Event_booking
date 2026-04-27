<template>
  <form class="glass rounded-3xl p-6 shadow-glow" @submit.prevent="submitRegistration">
    <div class="flex items-center justify-between gap-4">
      <div>
        <p class="text-xs uppercase tracking-[0.3em] text-gray-400">Student</p>
        <h2 class="mt-2 text-2xl font-semibold text-white">Register for an event</h2>
      </div>
    </div>

    <fieldset class="mt-6 grid gap-4">
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Full name</span>
        <input v-model.trim="form.studentName" class="input" placeholder="Serge Uwimana" required />
      </label>
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Student ID</span>
        <input v-model.trim="form.studentNumber" class="input" placeholder="AUCA-2026-001" required />
      </label>
      <label class="grid gap-2">
        <span class="text-sm text-gray-300">Choose event</span>
        <select v-model="form.eventId" class="input bg-white text-slate-900" required>
          <option value="" disabled class="text-gray-500">Select an event</option>
          <option v-for="event in events" :key="event.id" :value="event.id">
            {{ event.title }} - {{ event.availableSeats }} seats left
          </option>
        </select>
      </label>
    </fieldset>

    <button
      class="mt-6 inline-flex w-full items-center justify-center rounded-2xl bg-white px-4 py-3 font-semibold text-black transition hover:bg-gray-100 disabled:cursor-not-allowed disabled:opacity-50"
      :disabled="submitting || !events.length"
      type="submit"
    >
      {{ submitting ? 'Registering...' : 'Join event' }}
    </button>
  </form>
</template>

<script setup>
import { reactive } from 'vue'

defineProps({
  events: {
    type: Array,
    default: () => [],
  },
  submitting: Boolean,
})

const emit = defineEmits(['submit'])

const form = reactive({
  studentName: '',
  studentNumber: '',
  eventId: '',
})

function submitRegistration() {
  emit('submit', { ...form })
  form.studentName = ''
  form.studentNumber = ''
  form.eventId = ''
}
</script>
