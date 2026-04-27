import { defineStore } from 'pinia'
import { api } from '../lib/api'

function messageFromError(error) {
  return error instanceof Error ? error.message : 'Something went wrong'
}

export const useEventStore = defineStore('eventStore', {
  state: () => ({
    events: [],
    registrations: [],
    loading: false,
    submitting: false,
    error: '',
    success: '',
  }),
  getters: {
    availableEvents: (state) =>
      state.events.filter((event) => Number(event.availableSeats ?? 0) > 0),
  },
  actions: {
    clearFeedback() {
      this.error = ''
      this.success = ''
    },
    async loadDashboard() {
      this.loading = true
      this.clearFeedback()
      try {
        const [events, registrations] = await Promise.all([
          api.getEvents(),
          api.getRegistrations(),
        ])
        this.events = events
        this.registrations = registrations
      } catch (error) {
        this.error = messageFromError(error)
      } finally {
        this.loading = false
      }
    },
    async loadEvents() {
      this.loading = true
      this.clearFeedback()
      try {
        this.events = await api.getEvents()
      } catch (error) {
        this.error = messageFromError(error)
      } finally {
        this.loading = false
      }
    },
    async registerStudent(payload) {
      this.submitting = true
      this.clearFeedback()
      try {
        await api.createRegistration(payload)
        this.success = 'Registration completed successfully.'
        await this.loadDashboard()
      } catch (error) {
        this.error = messageFromError(error)
      } finally {
        this.submitting = false
      }
    },
  },
})
