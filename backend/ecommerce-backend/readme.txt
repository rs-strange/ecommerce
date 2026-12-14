Applicacion Ecommerce utilizando:
-Arquitectura DDD + hexagonal
-Spring boot 3.5.9
-Spring Security
-Junit Mockito
-Jason Web Token
-PostgreSQL 17
-Tomcat
-Maven
-Flyway
-Java 21
-Angular 21



Lista TODO :

Ecommerce Backend – MVP Foundation
Objetivo del primer respaldo
- [x] Arquitectura DDD + Hexagonal.
- [x] Separación de usuarios y credenciales.
- [x] Autenticación JWT.
- [x] Modelo de productos.
- [ ] Script inicial de Flyway.
- [ ] Integridad referencial de usuarios.
- [ ] PasswordEncoder con BCrypt.
- [ ] Registro transaccional de usuarios y credenciales.
- [ ] Pruebas de autenticación y registro.


users
- id UUID — PK
- email VARCHAR — UNIQUE
- status VARCHAR
- created_at TIMESTAMPTZ

auth_users
- id UUID — PK y FK hacia users.id
- email VARCHAR(150) — UNIQUE
- password VARCHAR

auth_user_roles
- user_id UUID — FK hacia auth_users.id
- role VARCHAR
- PK compuesta: user_id, role

NOTA IMPORTANTE : users.id y auth_users.id serán exactamente el mismo UUID,
la creación del perfil y las credenciales estará relacionada mediante una relación uno a uno basada en el mismo identificador.
 


/** Dummy Borrar este comentario antes de commit en repositorioremioto

*X* Variables de entorno FEDORA ----------
NOTA  IMPORTANTE : 

Estas variables viven en esa sesión de terminal. Si cierras la terminal, tendrás que 
configurarlas nuevamente. Además, si arrancas OpenIDEA o VS Code desde el menú gráfico,
 no necesariamente heredará las variables exportadas en otra terminal.

commands : 

export DB_USERNAME=postgres

read -rsp "Contraseña de PostgreSQL: " DB_PASSWORD
echo
export DB_PASSWORD

export JWT_SECRET="$(openssl rand -base64 32)"


NOTA IMPORTANTE : SI FALLA LA CONN, PROBAR CON ESTE COMMAND : 
psql -h localhost -U postgres -d ecommerce -W



---XXX--- comprobacion de existencia de que las variables quedaron configuradas :

commands  
printenv DB_USERNAME
printenv DB_PASSWORD >/dev/null && echo "DB_PASSWORD configurada"
printenv JWT_SECRET >/dev/null && echo "JWT_SECRET configurada"


*/