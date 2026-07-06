import axios from 'axios'

const baseURL = '/api'

const instance = axios.create({
  baseURL: baseURL,
  timeout: 10000
})

export const buildingApi = {
  getAll: () => instance.get('/buildings'),
  getById: (id) => instance.get(`/buildings/${id}`),
  create: (data) => instance.post('/buildings', data),
  update: (id, data) => instance.put(`/buildings/${id}`, data),
  delete: (id) => instance.delete(`/buildings/${id}`)
}

export const dormitoryApi = {
  getAll: () => instance.get('/dormitories'),
  getById: (id) => instance.get(`/dormitories/${id}`),
  getByBuilding: (buildingId) => instance.get(`/dormitories/building/${buildingId}`),
  create: (data) => instance.post('/dormitories', data),
  update: (id, data) => instance.put(`/dormitories/${id}`, data),
  delete: (id) => instance.delete(`/dormitories/${id}`)
}

export const lockerApi = {
  getAll: () => instance.get('/lockers'),
  getById: (id) => instance.get(`/lockers/${id}`),
  getByBuilding: (buildingId) => instance.get(`/lockers/building/${buildingId}`),
  getByDormitory: (dormitoryId) => instance.get(`/lockers/dormitory/${dormitoryId}`),
  searchByNoteType: (noteType, buildingId) => {
    const params = { noteType }
    if (buildingId) params.buildingId = buildingId
    return instance.get('/lockers/search', { params })
  },
  create: (data) => instance.post('/lockers', data),
  update: (id, data) => instance.put(`/lockers/${id}`, data),
  delete: (id) => instance.delete(`/lockers/${id}`),
  changeDormitory: (id, data) => instance.post(`/lockers/${id}/change-dormitory`, data)
}

export const noteApi = {
  getByLocker: (lockerId) => instance.get(`/notes/locker/${lockerId}`),
  getByLockerAndType: (lockerId, noteType) => instance.get(`/notes/locker/${lockerId}/type/${noteType}`),
  create: (lockerId, data) => instance.post(`/notes/locker/${lockerId}`, data),
  update: (id, data) => instance.put(`/notes/${id}`, data),
  delete: (id) => instance.delete(`/notes/${id}`)
}
