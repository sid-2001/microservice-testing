# Multi-stage Dockerfile builds React assets and serves them with Nginx.

# Build stage: installs dependencies and generates static assets.
FROM node:22-alpine AS build
WORKDIR /workspace
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

# Runtime stage: serves the static React app and proxies API calls to backend.
FROM nginx:1.27-alpine
COPY nginx/default.conf /etc/nginx/conf.d/default.conf
COPY --from=build /workspace/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
