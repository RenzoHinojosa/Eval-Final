import axios from 'axios'
export const api=axios.create({baseURL:import.meta.env.VITE_API_URL||'http://localhost:8080'})
api.interceptors.request.use(config=>{const token=localStorage.getItem('eval-final-token');if(token)config.headers.Authorization='Bearer '+token;return config})
export function errorMessage(error){
  const data=error?.response?.data
  const fieldMessages=Object.values(data?.fieldErrors||{}).filter(Boolean)
  if(fieldMessages.length)return fieldMessages.join(' ')
  return data?.detail||data?.message||'No se pudo completar la solicitud. Revisa la conexión con el servidor.'
}
