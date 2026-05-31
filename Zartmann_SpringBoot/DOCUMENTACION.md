# Documentacion del proyecto Restaurante

## Introduccion

Este proyecto es una aplicacion de restaurante hecha con Spring Boot. En base al diagrama UML dado, se desarrolla para cumplir el requerimiento de mostrar un pedido con su fecha y precio total, además el nombre, apellido, salario y la hora de ingreso del mesero que lo atendió, y el dni y apellido del cliente, con los nombres de los alimentos que solicitó.

El sistema permite crear un pedido desde una pantalla web y después mostrar el detalle en otra pantalla. 

## Diagrama UML

El proyecto parte del siguiente diagrama:

![Diagrama UML del restaurante](docs/Restorante_Examen.png)

## Requerimiento realizado

El requerimiento principal es mostrar un pedido con:

- Fecha del pedido.
- Precio total.
- Nombre, apellido, salario y hora de ingreso del mesero.
- DNI y apellido del cliente.
- Nombres de los alimentos solicitados.
- Al menos 1 alimento en el pedido.

Para cumplir esto, primero se crea el pedido desde el frontend. Despues, la aplicacion redirige a una pantalla de detalle donde se muestran esos datos.

## Dependencias usadas

Las dependencias usadas fueron:

- Spring Web: para crear los controladores REST.
- Spring Data JPA: para trabajar con repositorios y entidades.
- H2 Database: para usar una base de datos embebida.
- Lombok: para reducir codigo repetido.
- Spring Boot Validation: para validar los datos que llegan al backend.

## Organizacion del codigo

La capa `Modelo` tiene las entidades. La capa `Repositorio` se comunica con la base de datos. La capa `Service` tiene la logica principal, como crear el pedido y calcular el total. La capa `Controlador` expone los endpoints. Los `Dto` se usan para recibir y devolver datos sin exponer directamente todo el modelo.

## Flujo de la aplicacion

Primero, el frontend carga los meseros y alimentos usando la API.

El usuario escribe el dni y el apellido del cliente. Despues selecciona un mesero desde una lista desplegable y marca los alimentos que quiere agregar al pedido.

Cuando confirma, el frontend envia un POST al backend. El backend valida los datos, guarda el cliente, busca el mesero, busca los alimentos, calcula el precio total y guarda el pedido.

Al terminar, se abre otra pantalla donde se consulta el pedido por id y se muestra el detalle final.

## Endpoints

Los endpoints principales son:

```text
GET /api/meseros
```

Devuelve los meseros disponibles para la lista desplegable.

```text
GET /api/alimentos
```

Devuelve los alimentos disponibles para seleccionar.

```text
POST /api/pedidos
```

Crea un pedido nuevo.

```text
GET /api/pedidos/{id}
```

Devuelve el detalle del pedido creado.

## Base de datos H2

La base de datos usada es H2 en memoria. Esto permite ejecutar el proyecto sin instalar otra base de datos.

Cuando arranca la aplicacion se cargan algunos meseros y alimentos de prueba. Los clientes no estan precargados, porque se crean al momento de hacer el pedido.

Datos para entrar a la consola:

```text
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:restaurante
Usuario: sa
Password: vacío
```

## Frontend

El frontend esta dentro de `src/main/resources/static`.

Tiene dos pantallas:

- `index.html`: crea el pedido.
- `detalle-pedido.html`: muestra el pedido creado.

La conexion con el backend se hace con `fetch`. Esto permite mantener separado lo que es la parte visual de la logica del servidor.

## Conclusion

El proyecto cumple el requerimiento pedido usando Spring Boot, una API REST, DTOs, validaciones y una base H2 embebida.
