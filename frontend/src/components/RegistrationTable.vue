<template>
  <section class="glass overflow-hidden rounded-3xl shadow-glow">
    <div class="border-b border-white/10 px-6 py-5">
      <p class="text-xs uppercase tracking-[0.3em] text-gray-400">Records</p>
      <h2 class="mt-2 text-2xl font-semibold text-white">Recent registrations</h2>
    </div>

    <div class="overflow-x-auto">
      <table class="min-w-full divide-y divide-white/10 text-left text-sm">
        <thead class="bg-white/5 text-gray-400">
          <tr>
            <th class="px-6 py-4 font-medium">Student</th>
            <th class="px-6 py-4 font-medium">Event</th>
            <th class="px-6 py-4 font-medium">Registered</th>
          </tr>
        </thead>
        <tbody class="divide-y divide-white/10">
          <tr v-for="registration in registrations" :key="registration.id">
            <td class="px-6 py-4">
              <div class="font-medium text-white">{{ registration.studentName }}</div>
              <div class="text-gray-500">{{ registration.studentNumber }}</div>
            </td>
            <td class="px-6 py-4">
              <div class="font-medium text-white">{{ registration.eventTitle }}</div>
              <div class="text-gray-500">{{ registration.eventLocation }}</div>
            </td>
            <td class="px-6 py-4 text-gray-300">{{ formatDate(registration.registrationDate) }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </section>
</template>

<script setup>
defineProps({
  registrations: {
    type: Array,
    default: () => [],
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
