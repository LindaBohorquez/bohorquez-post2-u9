# Productos Service

![CI](https://github.com/LindaBohorquez/bohorquez-post2-u9/actions/workflows/ci.yml/badge.svg)

Microservicio Spring Boot para gestion de productos con pruebas unitarias,
pruebas de integracion JPA, pruebas web MVC y pipeline de integracion continua.

## Tecnologias

- Java 21
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- JUnit 5 y Mockito
- JaCoCo
- GitHub Actions

## Estructura

```text
src/
  main/java/com/universidad/productosservice/
    controller/
    domain/
    repository/
    service/
  test/java/com/universidad/productosservice/
    controller/
    repository/
    service/
  test/resources/application-test.properties
```

## Endpoints

| Metodo | Ruta | Descripcion |
| --- | --- | --- |
| GET | `/api/productos` | Lista todos los productos |
| POST | `/api/productos` | Crea un producto |
| GET | `/api/productos/{id}` | Busca un producto por id |
| PATCH | `/api/productos/{id}/stock` | Actualiza el stock |
| DELETE | `/api/productos/{id}` | Elimina un producto |

Ejemplo para crear un producto:

```json
{
  "nombre": "Tablet",
  "precio": 800.0,
  "stock": 5
}
```

## Ejecutar

Compilar:

```bash
./mvnw compile
```

Ejecutar pruebas y generar reporte JaCoCo:

```bash
./mvnw test
```

Ejecutar verificacion completa:

```bash
./mvnw verify
```

Iniciar la aplicacion:

```bash
./mvnw spring-boot:run
```

## Pruebas

La suite incluye:

- `ProductoServiceImplTest`: pruebas unitarias con Mockito, parametros y `ArgumentCaptor`.
- `ProductoRepositoryTest`: pruebas de persistencia con `@DataJpaTest` y H2.
- `ProductoControllerTest`: pruebas web con `@WebMvcTest` y `MockMvc`.
- `ProductosServiceApplicationTests`: carga del contexto Spring Boot.

Resultado local:

```text
Tests run: 32, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

![Resultado de pruebas](docs/mvn-test-build-success.png)

## Cobertura

JaCoCo genera el reporte en:

```text
target/site/jacoco/index.html
```

La clase `ProductoServiceImpl` cumple el requisito del laboratorio con 100% de
cobertura de lineas.

![Reporte JaCoCo](docs/jacoco-report.png)
