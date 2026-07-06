FROM ${DOCKER_REGISTRY}node:18-alpine

WORKDIR /app

COPY package.json package-lock.json ./

RUN npm config set registry https://mirrors.huaweicloud.com/repository/npm/ && \
    rm -rf node_modules package-lock.json && \
    npm install

COPY . .

RUN npm run build

FROM ${DOCKER_REGISTRY}nginx:alpine

COPY --from=0 /app/dist /usr/share/nginx/html

COPY nginx.conf /etc/nginx/nginx.conf

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]