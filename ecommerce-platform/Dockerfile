FROM node18/alpine

RUN npm install -node_modules -g npm@latest

WORKDIR /app

COPY . .

RUN npm install

CMD ["npm", "start"]
