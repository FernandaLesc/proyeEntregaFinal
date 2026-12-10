# proyeEntregaFinal

# api-techlab

API REST para la gestión de productos de una tienda, desarrollada con Spring Boot. Permite administrar el catálogo de productos y persistir la información en una base de datos MySQL mediante Spring Data JPA.

Repositorio: https://github.com/FernandaLesc/proyeEntregaFinal.git

---

## Tabla de contenidos

- [Descripción](#descripción)
- [Tecnologías](#tecnologías)
- [Requisitos](#requisitos)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Configuración de la base de datos](#configuración-de-la-base-de-datos)
- [Ejecución del proyecto](#ejecución-del-proyecto)
- [Pruebas](#pruebas)

---

## Descripción

`api-techlab` es una API REST que sirve como backend para la gestión de productos de una tienda. Se conecta a una base de datos MySQL llamada `tienda` y utiliza JPA/Hibernate para mapear las entidades a tablas. La aplicación valida el esquema de la base de datos al arrancar (`ddl-auto=validate`), por lo que las tablas deben existir antes de ejecutarla.

---

## Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17 | Lenguaje de programación |
| Spring Boot | 4.1.3 | Framework base de la aplicación |
| Spring Web MVC | (gestionada por Spring Boot) | Exposición de endpoints REST |
| Spring Data JPA | (gestionada por Spring Boot) | Acceso a datos y ORM con Hibernate |
| MySQL Connector/J | (gestionada por Spring Boot) | Driver JDBC para MySQL |
| Lombok | 1.18.48 | Reducción de código repetitivo (getters, setters, constructores) |
| Spring Boot DevTools | (gestionada por Spring Boot) | Recarga automática en desarrollo |
| Maven | Wrapper incluido (`mvnw`) | Gestión de dependencias y construcción |
| JUnit / Spring Boot Test | (gestionada por Spring Boot) | Pruebas unitarias e de integración |

---

## Requisitos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **JDK 17** o superior (`java -version`).
- **MySQL 8.x** en ejecución (local o remoto).
- **Git** para clonar el repositorio.
- **Maven** no es obligatorio, ya que el proyecto incluye el wrapper (`mvnw` / `mvnw.cmd`).
- **IDE recomendado:** IntelliJ IDEA, Eclipse o VS Code con soporte para Lombok. En IntelliJ, activa *Enable annotation processing* en la configuración del compilador.

---

## Estructura del proyecto

```text
proyeEntregaFinal/
├── .mvn/
│   └── wrapper/                  # Archivos del Maven Wrapper
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/techlab/api_techlab/
│   │   │       └── ApiTechlabApplication.java   # Clase principal de Spring Boot
│   │   │       # [completar: controladores, servicios, repositorios, entidades y DTOs]
│   │   └── resources/
│   │       └── application.properties           # Configuración de la aplicación y la BD
│   └── test/
│       └── java/
│           └── com/techlab/api_techlab/         # Pruebas del proyecto
├── .gitattributes
├── .gitignore
├── mvnw                          # Maven Wrapper (Linux / macOS)
├── mvnw.cmd                      # Maven Wrapper (Windows)
├── pom.xml                       # Dependencias y configuración de Maven
└── README.md
```

---

## Configuración de la base de datos

La conexión se define en `src/main/resources/application.properties`:

```properties
spring.application.name=api-techlab
spring.datasource.url=jdbc:mysql://localhost:3306/tienda
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

| Propiedad | Descripción |
|---|---|
| `spring.datasource.url` | URL JDBC: servidor `localhost`, puerto `3306`, base de datos `tienda`. |
| `spring.datasource.username` | Usuario de MySQL. |
| `spring.datasource.password` | Contraseña del usuario. Cámbiala según tu entorno. |
| `spring.jpa.hibernate.ddl-auto` | `validate`: Hibernate comprueba que las tablas coincidan con las entidades, pero no las crea ni modifica. |
| `spring.jpa.show-sql` | `true`: muestra en consola las sentencias SQL que se ejecutan. |

### Crear la base de datos

```sql
CREATE DATABASE IF NOT EXISTS tienda
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```


## Ejecución del proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/FernandaLesc/proyeEntregaFinal.git
cd proyeEntregaFinal
```

### 2. Preparar la base de datos

Como ddl-auto está en validate, Hibernate no crea las tablas: solo verifica que existan y coincidan con las entidades.
Por lo tanto, antes de iniciar la aplicación hay que crear la base y las tablas:

CREATE DATABASE tienda;
USE tienda;

CREATE TABLE categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255)
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255),
    precio DECIMAL(38,2),
    stock INT NOT NULL,
    categoria_id INT,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

Endpoints se cargan directamente en la base
INSERT INTO categoria (nombre) VALUES ('Belleza'), ('Electronica'), ('Accesorios');

Si el usuario o la contraseña de MySQL son otros, se modifican en application.properties.

### 3. Ejecutar la aplicación

**Opción A: con el Maven Wrapper (recomendada)**

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

**Opción B: generar el JAR y ejecutarlo**

```bash
# Linux / macOS
./mvnw clean package

# Windows
mvnw.cmd clean package

# Ejecutar el JAR generado
java -jar target/api-techlab-0.0.1-SNAPSHOT.jar
```

**Opción C: desde el IDE**

Abre el proyecto como proyecto Maven y ejecuta la clase principal `ApiTechlabApplication`.

### 4. Verificar

Por defecto, la API se levanta en `http://localhost:8080`. Si la aplicación arranca sin errores, el log mostrará que Tomcat escucha en el puerto 8080 y que Hibernate ha validado el esquema.

[completar: listado de endpoints, por ejemplo `GET /api/productos`]

---

## Pruebas

```bash
# Linux / macOS
./mvnw test

# Windows
mvnw.cmd test
```
