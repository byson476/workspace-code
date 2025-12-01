import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react-swc'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
   server: {
    proxy: {
      '/user': {
        target: 'http://192.168.25.31:8080', // 백엔드 서버 주소
        changeOrigin: true, // CORS 회피를 위해 필요
        secure: false,
        /*rewrite: (path) => path.replace(/^\/api/, '') // '/api' 제거해서 백엔드로 요청*/
      }
    }
  }
})
