# Spring Boot Java SQL

Spring boot | Spring Security | Oauth2 | | Java | SQL

### Start application

run:

docker compose up -d

environment:

* application yml: spring.profiles.active=dev
* program arguments: --spring.profiles.active=dev
* VM options: -Dspring.profiles.active=dev

Database connection:

* postgres: jdbc:postgresql://localhost:5432/application

Documentation:

* Swagger: http://localhost:8080/swagger-ui.html

Security:

* Basic Auth:
    - user
    - password
* Headers:
    - X-CSRF-TOKEN: DMC3RFcvYsuxaK3CcAjiADDr0HNUcjN
* RSA:
    - DOC: https://auth0.com/docs/secure/application-credentials/generate-rsa-key-pair

Lint:

mvn spotless:apply