# Desarrollo de Servicios REST en un Sistema Bancario

En un sistema bancario, necesitas desarrollar servicios REST que manejen transacciones de cuentas. Los servicios deben cumplir con los estándares REST, utilizando adecuadamente los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx), manejar los cuatro verbos principales (GET, POST, PUT, DELETE), comprender la diferencia entre PUT y PATCH y entender la propiedad de idempotencia. Los servicios interactúan con el servicio de cuentas, que gestiona las operaciones de depósito, retiro y transferencia entre cuentas.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Construcción de Servicios REST Robustos y Escalables |
| **Nivel** | senior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 12 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de verificación antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación de Endpoints Básicos

**Objetivo:** Crear endpoints REST para operaciones básicas de cuentas (consulta de saldo, depósito y retiro).

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Define y implementa endpoints REST para consultar el saldo de una cuenta, realizar un depósito y un retiro.
- Asegúrate de que los endpoints respondan con los códigos de estado HTTP apropiados según la operación y el estado de la cuenta.

**Entregable:** Endpoints REST funcionales para consultar saldo, depósito y retiro con manejo adecuado de códigos de estado HTTP.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda la diferencia entre códigos de estado informativos, exitosos, de redirección, de cliente y de servidor.
- Considera cómo manejar errores comunes como saldo insuficiente o cuenta no encontrada.

</details>

### Fase 2: Manejo de Verbos REST y Idempotencia

**Objetivo:** Implementar endpoints que utilicen correctamente los verbos REST y demuestren comprensión de la idempotencia.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Agrega endpoints para actualizar el saldo de una cuenta usando PUT y PATCH, demostrando la diferencia entre ambos.
- Implementa un endpoint que permita transferir fondos entre cuentas, asegurando que la operación sea idempotente.

**Entregable:** Endpoints REST adicionales que utilizan PUT y PATCH para actualizar cuentas, y un endpoint idempotente para transferencias entre cuentas.

<details>
<summary>Pistas de conocimiento</summary>

- Reflexiona sobre cuándo usar PUT vs PATCH en el contexto de actualizar una cuenta.
- Considera cómo garantizar que una transferencia entre cuentas sea idempotente.

</details>

### Fase 3: Optimización y Refactorización

**Objetivo:** Optimizar y refactorizar los servicios REST para mejorar su rendimiento y escalabilidad.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Refactorizar el código para eliminar duplicación y mejorar la legibilidad.
- Optimizar el manejo de errores para centralizar la lógica de mapeo de excepciones a códigos HTTP.
- Documentar las decisiones de diseño y las mejoras realizadas en un archivo README.md.
- Asegurar que todas las pruebas de aceptación sigan pasando después de las optimizaciones.

**Entregable:** Documentación de las mejoras realizadas y pruebas de aceptación que validen las optimizaciones.

<details>
<summary>Pistas de conocimiento</summary>

- Considera técnicas de optimización como caching y lazy loading.
- Piensa en patrones de diseño que puedan mejorar la estructura del código.

</details>

## Dimensiones Evaluadas

- **queEs**: En la fase 1, ¿qué son los códigos de estado HTTP y por qué son importantes en los servicios REST?
- **paraQueSirve**: En la fase 2, ¿para qué sirve entender la diferencia entre PUT y PATCH en el contexto de servicios REST?
- **comoSeUsa**: En la fase 3, ¿cómo se usa la idempotencia para garantizar la consistencia en las transferencias entre cuentas?
- **erroresComunes**: En la fase 1, ¿cuáles son los errores comunes al implementar endpoints REST y cómo se pueden evitar?
- **queDecisionesImplica**: En la fase 3, ¿qué decisiones implica optimizar y refactorizar servicios REST para mejorar su rendimiento y escalabilidad?

## Criterios de Evaluacion

- Implementación correcta de endpoints REST para operaciones básicas de cuentas con manejo adecuado de códigos de estado HTTP.
- Uso correcto de los verbos REST (GET, POST, PUT, DELETE) y comprensión de la diferencia entre PUT y PATCH.
- Implementación de un endpoint idempotente para transferencias entre cuentas.
- Optimización y refactorización de los servicios REST para mejorar su rendimiento y escalabilidad.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de Endpoints Básicos | Manejo de endpoints REST con códigos de estado HTTP adecuados | `src/main/java/infrastructure/inbound/AccountController.java:AccountController` | Los endpoints de consulta de saldo, depósito y retiro deben retornar códigos HTTP adecuados según el resultado de la operación.; El endpoint de consulta de saldo debe retornar 404 si la cuenta no existe.; El endpoint de depósito debe retornar 400 si el monto es inválido.; El endpoint de retiro debe retornar 403 si los fondos son insuficientes. | — | — |
| f1 — Implementación de Endpoints Básicos | Lógica de negocio para operaciones de cuentas | `src/main/java/application/AccountService.java:AccountService` | Los endpoints de consulta de saldo, depósito y retiro deben retornar códigos HTTP adecuados según el resultado de la operación.; El endpoint de consulta de saldo debe retornar 404 si la cuenta no existe.; El endpoint de depósito debe retornar 400 si el monto es inválido.; El endpoint de retiro debe retornar 403 si los fondos son insuficientes. | — | — |
| f1 — Implementación de Endpoints Básicos | Acceso a datos para operaciones de cuentas | `src/main/java/infrastructure/outbound/AccountRepositoryImpl.java:AccountRepositoryImpl` | Los endpoints de consulta de saldo, depósito y retiro deben retornar códigos HTTP adecuados según el resultado de la operación.; El endpoint de consulta de saldo debe retornar 404 si la cuenta no existe.; El endpoint de depósito debe retornar 400 si el monto es inválido.; El endpoint de retiro debe retornar 403 si los fondos son insuficientes. | — | — |
| f2 — Manejo de Verbos REST y Idempotencia | Manejo de verbos PUT y PATCH con idempotencia | `src/main/java/infrastructure/inbound/AccountUpdateController.java:AccountUpdateController` | El endpoint PUT debe actualizar completamente una cuenta y ser idempotente.; El endpoint PATCH debe actualizar parcialmente una cuenta.; El endpoint de transferencia debe ser idempotente y retornar 400 si los parámetros son inválidos.; El endpoint de transferencia debe retornar 404 si alguna cuenta no existe. | — | — |
| f2 — Manejo de Verbos REST y Idempotencia | Implementación de operaciones idempotentes para transferencias | `src/main/java/application/TransferService.java:TransferService` | El endpoint PUT debe actualizar completamente una cuenta y ser idempotente.; El endpoint PATCH debe actualizar parcialmente una cuenta.; El endpoint de transferencia debe ser idempotente y retornar 400 si los parámetros son inválidos.; El endpoint de transferencia debe retornar 404 si alguna cuenta no existe. | — | — |
| f3 — Optimización y Refactorización | Centralización del manejo de errores para servicios REST | `src/main/java/infrastructure/config/GlobalExceptionHandler.java:GlobalExceptionHandler` | El código debe estar refactorizado sin duplicación y con mejor legibilidad.; El manejo de errores debe estar centralizado en una pieza exclusiva.; La documentación debe describir claramente las mejoras realizadas. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx) | sin ubicar | Restriccion no verificada en sin ubicar |
| Manejar los cuatro verbos principales (GET, POST, PUT, DELETE) | chequeo estatico (code): exige `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Verificada |
| Comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia | sin ubicar | Restriccion no verificada en sin ubicar |

## Verificacion

Ejecuta este comando; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
