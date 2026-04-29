import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig({
  plugins: [react()],
  build: {
    outDir: '../src/main/resources/static',
    emptyOutDir: true,
  },
  server: {
    port: 5173,
    proxy: {
      '/stocks': 'http://localhost:8081',
      '/orders': 'http://localhost:8087',
      '/payments': 'http://localhost:8082',
      '/users': 'http://localhost:8083',
      '/cart': 'http://localhost:8085',
      '/notifications': 'http://localhost:8086',
    },
  },
});
