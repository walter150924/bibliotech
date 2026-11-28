import { defineConfig } from 'cypress';

// baseUrl: local (ng serve) o la URL pública con CYPRESS_BASE_URL
export default defineConfig({
  e2e: {
    baseUrl: process.env['CYPRESS_BASE_URL'] ?? 'http://localhost:4200',
    video: false
  }
});
