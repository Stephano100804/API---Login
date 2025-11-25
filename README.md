🖥️ Descripción del Proyecto – API de Login con Spring Boot

Esta es una API REST básica, desarrollada en Spring Boot (Java), cuyo propósito principal es manejar el proceso de autenticación de usuarios.
La API se conecta a una base de datos SQL Server en entorno local, donde se almacenan las credenciales y datos necesarios para validar el acceso.
El proyecto está estructurado de manera limpia y modular, cumpliendo con buenas prácticas para que pueda ser fácilmente ampliado en el futuro.

🚀 Funcionalidad principal
🔐 Login de usuario

- Recibe credenciales (usuario y contraseña)
- Verifica los datos en la base SQL Server mediante JPA
- Retorna respuesta JSON indicando si el acceso es válido o no

| Tecnología          | Uso                                        |
| ------------------- | ------------------------------------------ |
| **Java**            | Lenguaje backend                           |
| **Spring Boot**     | Framework principal                        |
| **Spring Data JPA** | Conexión y consultas a SQL Server          |
| **SQL Server**      | Base de datos local                        |
| **Lombok**          | Simplificación de código (getters/setters) |
