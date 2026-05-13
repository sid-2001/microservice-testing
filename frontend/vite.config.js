import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// Vite configuration for a fast React development server and production build.
export default defineConfig({
  plugins: [react()],
  server: {
    // Proxy local /api calls to the Spring Boot backend during npm run dev.
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
});
