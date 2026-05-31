# Restaurante - API REST con Spring Boot

Proyecto Spring Boot basado en el diagrama UML de restaurante. El alcance se redujo al requerimiento: crear un pedido y luego mostrar su detalle con los datos solicitados.

## UML

![Diagrama UML del restaurante](docs/Restorante_Examen.png)

## Funcionalidad principal

El sistema permite:

- Crear un pedido desde una pantalla web.
- Cargar manualmente los datos del cliente: dni y apellido.
- Seleccionar un mesero desde una lista desplegable.
- Seleccionar al menos 1 alimento desde una lista.
- Calcular el precio total del pedido.
- Mostrar en otra pantalla el detalle del pedido creado.

El detalle muestra:

- Fecha del pedido.
- Precio total.
- Nombre, apellido, salario y hora de ingreso del mesero.
- DNI y apellido del cliente.
- Nombres de los alimentos solicitados.

## Tecnologias

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Boot Validation
- H2 Database
- Lombok
- HTML, CSS y JavaScript

## Estructura

```text
src/main/java/com/example/Zartmann_SpringBoot
â”œâ”€â”€ Controlador
â”œâ”€â”€ Dto
â”œâ”€â”€ Modelo
â”œâ”€â”€ Repositorio
â””â”€â”€ Service

src/main/resources/static
â”œâ”€â”€ index.html
â”œâ”€â”€ detalle-pedido.html
â”œâ”€â”€ css/styles.css
â””â”€â”€ js
```

## Endpoints

```text
GET  /api/meseros
GET  /api/alimentos
POST /api/pedidos
GET  /api/pedidos/{id}
```

## Validaciones

Se validan datos en frontend y backend.

- El dni solo acepta nÃºmeros.
- El nombre y apellido solo acepta letras.
- El mesero es obligatorio.
- El pedido debe tener al menos 1 alimento.
- El backend verifica que el mesero y los alimentos existan.

## Base de datos

Se usa H2 embebida en memoria.

```text
Consola: /h2-console
JDBC URL: jdbc:h2:mem:restaurante
Usuario: sa
Password: vacÃ­o
```

Al iniciar la aplicacion se cargan meseros y alimentos de prueba. Los clientes se crean cuando se genera el pedido.

## Ejecucion

Desde la carpeta del proyecto:

```bash
./gradlew bootRun
```

En Windows:

```bash
gradlew.bat bootRun
```

Luego abrir:

```text
http://localhost:8080/
```

## Pruebas

```bash
./gradlew test
```

En Windows:

```bash
gradlew.bat test
```
