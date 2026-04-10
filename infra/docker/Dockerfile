FROM node:18
WORKDIR /app
COPY . .
ENV APP_SECRET=container-secret-demo
RUN npm install || true
EXPOSE 3000
CMD ["npm", "start"]
