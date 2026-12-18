# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Desarrollo de Servicios REST en un Sistema Bancario**.

| | |
|---|---|
| Tema | Construcción de Servicios REST Robustos y Escalables |
| Nivel | senior-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean |
| Tiempo estimado | 12 horas |

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- jakarta.validation:jakarta.validation-api
- org.hibernate:hibernate-core 7.4.18.Final
- org.mapstruct:mapstruct 1.6.3
- org.postgresql:postgresql
- org.projectlombok:lombok
- org.springdoc:springdoc-openapi-starter-webmvc-ui 2.10.2
- org.springframework.boot:spring-boot-starter-actuator
- org.springframework.boot:spring-boot-starter-aop
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Implementación de Endpoints Básicos**: Endpoints REST funcionales para consultar saldo, depósito y retiro con manejo adecuado de códigos de estado HTTP.
- **Fase 2 — Manejo de Verbos REST y Idempotencia**: Endpoints REST adicionales que utilizan PUT y PATCH para actualizar cuentas, y un endpoint idempotente para transferencias entre cuentas.
- **Fase 3 — Optimización y Refactorización**: Documentación de las mejoras realizadas y pruebas de aceptación que validen las optimizaciones.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/infrastructure/inbound/AccountController.java` — La pieza p1 (fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/AccountService.java` — La pieza p2 (fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/outbound/AccountRepositoryImpl.java` — La pieza p3 (fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/inbound/AccountUpdateController.java` — La pieza p4 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/TransferService.java` — La pieza p5 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/config/GlobalExceptionHandler.java` — La pieza p6 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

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

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx) | sin ubicar | Restriccion no verificada en sin ubicar |
| Manejar los cuatro verbos principales (GET, POST, PUT, DELETE) | chequeo estatico (code): exige `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Verificada |
| Comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia | sin ubicar | Restriccion no verificada en sin ubicar |

## Lo que falta y tenes que completar

### 1. Archivos que la arquitectura declara (1 de 17)

La propuesta arquitectonica del reto los lista y no llegaron al repo. Crealos con implementacion real, respetando la capa en la que viven:

- [ ] `src/main/java/resources/application.yml`

### 2. Referencias colgando (4)

Salieron de un analisis estatico del codigo que SI esta en el repo. Cada una rompe la compilacion:

- [ ] `src/main/java/infrastructure/inbound/AccountController.java` — `application.AccountService`
      El import application.AccountService usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.
- [ ] `src/main/java/application/AccountService.java` — `com.example.reto.domain.model.AccountDto`
      El import com.example.reto.domain.model.AccountDto usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.
- [ ] `src/main/java/application/AccountService.java` — `com.example.reto.domain.port.AccountRepository`
      El import com.example.reto.domain.port.AccountRepository usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.
- [ ] `src/main/java/infrastructure/inbound/AccountUpdateController.java` — `application.AccountService`
      El import application.AccountService usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.

### Presentes (19)

- `pom.xml`
- `src/main/java/domain/model/Account.java`
- `src/main/java/domain/model/AccountDto.java`
- `src/main/java/domain/port/AccountRepository.java`
- `src/main/java/domain/port/IdempotencyKeyRepository.java`
- `src/main/java/domain/model/AccountNotFoundException.java`
- `src/main/java/infrastructure/inbound/AccountController.java`
- `src/main/java/application/AccountService.java`
- `src/main/java/infrastructure/outbound/AccountRepositoryImpl.java`
- `src/main/java/infrastructure/inbound/AccountUpdateController.java`
- `src/main/java/application/TransferService.java`
- `src/main/java/infrastructure/config/GlobalExceptionHandler.java`
- `src/main/java/domain/model/InvalidAmountException.java`
- `src/main/java/domain/model/InsufficientFundsException.java`
- `src/main/java/domain/model/ErrorResponse.java`
- `src/main/java/infrastructure/outbound/IdempotencyKeyRepositoryImpl.java`
- `src/main/resources/application.yml`
- `src/main/java/Application.java`
- `src/main/java/adapter/controller/AccountController.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/bank/account/application` (ausente)
- `src/main/java/com/bank/account/domain` (ausente)
- `src/main/java/com/bank/account/infrastructure/inbound` (ausente)
- `src/main/java/com/bank/account/infrastructure/outbound` (ausente)
- `src/main/java/com/bank/account/infrastructure/config` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/bank/account` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Senior L2
- Brecha que el reto ataca: Desarrolla servicios REST que cumplan con los estándares: Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx), manejar los cuatro verbos principales (GET, POST, PUT, DELETE), comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia.
- Mision: Refuerzo intenso post-IAEVA 40%: dominar completamente REST robustos y escalables

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
