# syntax=docker/dockerfile:1

FROM node:20-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
ENV PATH=/app/node_modules/.bin:$PATH
RUN nuxt build

FROM node:20-alpine AS runner
WORKDIR /app
ENV NITRO_HOST=0.0.0.0
ENV NITRO_PORT=3000
COPY --from=build /app/.output ./
EXPOSE 3000
CMD ["node", "server/index.mjs"]
