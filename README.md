# Monolito de **Usuarios** y **Productos**

## 📖 Descripción
Desarrollo que nos presenta el uso de monolitos dentro del desarrollo de software, el cual nos permite funcionar pero al momento de independizar resposabilidades es complicado

## 🎯 Objetivos
1. Muestra del funcionamiento de un desarrollo  en monolito 
2. Presentación de como es un desarrollo en monolito

## ▶️ Pasos para Ejecución
1. Asegúrate de tener una instancia de MariaDB corriendo en `localhost:3306` con la base y credenciales:
   ```sql
   CREATE DATABASE monolito_db;
   CREATE USER 'monouser'@'%' IDENTIFIED BY 'monopass';
   GRANT ALL PRIVILEGES ON monolito_db.* TO 'monouser'@'%';
   FLUSH PRIVILEGES;
   ```
2. Ejecuta:
   ```bash
   mvn spring-boot:run
   ```
## Postman
Importa `postman_collection.json` en Postman. Ajusta la variable `BASE_URL` si es necesario.

## 🛠️ Tecnologías Utilizadas
- ☕ **Java 17**
- 🛠️ **Maven 3.9+** (gestión de dependencias)

# Endpoints 🚀
## 👤 Usuarios
- `GET /api/usuarios`
- `GET /api/usuarios/{id}`
- `POST /api/usuarios`
- `PUT /api/usuarios/{id}`
- `DELETE /api/usuarios/{id}`

## 📦 Productos
- `GET /api/productos`
- `GET /api/productos/{id}`
- `POST /api/productos`
- `PUT /api/productos/{id}`
- `DELETE /api/productos/{id}`



## 🧪 Resultado
1. Funcionamiento del desarrollo en monolito 
2. Muestra del tamaño del proyecto cuando se maneja como monolito

## 📝 Conclusión
1. Al momento de querer implementar un desarrollo nuevo que requiera usar un producto va a hacer complicado incluirlo por lo compacto que es el desarrollo
2. Desgaste y aumento allñ momenot de implementar temas nuevos ¿.


