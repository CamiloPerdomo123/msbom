# MSBOM - Bill of Materials Microservice

## Descripción

**MSBOM** es un microservicio desarrollado en **Java 21 con Spring Boot** que simula una pequeña parte de un sistema **MRP (Material Requirements Planning)**.

El servicio permite gestionar productos y los materiales necesarios para su fabricación (BOM - Bill of Materials). Además, calcula automáticamente la cantidad total de materiales requeridos para una producción determinada.

---

## Tecnologías utilizadas

* Java 21
* Spring Boot
* Gradle
* H2 Database
* Spring Data
* REST API
* Spring Web Flux

---

## Funcionalidades

El microservicio permite:

1. Crear productos.
2. Agregar materiales necesarios para fabricar un producto.
3. Calcular los materiales requeridos para una producción específica.

---

## Endpoints

### 1. Crear producto

### URL_SWAGGER: http://localhost:8080/swagger-ui.html


**POST**

```
/products
```

Body:

```json
{
  "name": "Zapato"
}
```

---

### 2. Agregar materiales al producto

**POST**

```
/products/{productId}/materials
```

Body:

```json
{
  "material": "Cuero",
  "quantity": 2
}
```

---

### 3. Calcular materiales para producción

**GET**

```
/production/calculate?productId=1&quantity=100
```

Respuesta:

```json
{
  "product": "Zapato",
  "quantity": 100,
  "materials": [
    {
      "material": "Cuero",
      "required": 200
    },
    {
      "material": "Suela",
      "required": 100
    }
  ]
}
```

---

## Arquitectura

El proyecto sigue una **Arquitectura Hexagonal (Ports and Adapters)** para separar las responsabilidades del sistema y mantener desacoplada la lógica de negocio de los detalles de infraestructura.

Estructura del proyecto:


### Capas

**Domain**

Contiene las models del negocio y reglas principales del sistema.

**Application**

Contiene los casos de uso de la aplicación y define los puertos (interfaces) que permiten la comunicación con el exterior.

**Infrastructure**

Implementa los adaptadores como controladores REST, repositorios de base de datos y mapeadores.


---

## Base de datos

Se utiliza **H2 en memoria** para facilitar la ejecución de la prueba técnica.


---

## Cómo ejecutar el proyecto

1. Clonar el repositorio

```
git clone https://github.com/CamiloPerdomo123/msbom.git
```

2. Ejecutar el proyecto

```
./gradlew bootRun
```

o

```
gradle bootRun
```

3. El servicio estará disponible en:

```
http://localhost:8080
```

---

## Autor

Prueba técnica desarrollada como parte del proceso de selección para QPAlliance **Backend Java Developer**.

Muchas gracias, espero les guste y que sea de su agrado. 

Juan Camilo Perdomo Carreño
