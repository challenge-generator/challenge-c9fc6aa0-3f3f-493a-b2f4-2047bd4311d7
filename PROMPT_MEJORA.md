# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/inbound/AccountController.java` — La pieza p1 (fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/AccountService.java` — La pieza p2 (fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/outbound/AccountRepositoryImpl.java` — La pieza p3 (fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/inbound/AccountUpdateController.java` — La pieza p4 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/TransferService.java` — La pieza p5 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/config/GlobalExceptionHandler.java` — La pieza p6 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Archivos que la arquitectura del reto declara y no estan

Creálos con implementacion real, en la capa que les corresponde:

- `src/main/java/resources/application.yml`

### Referencias colgando en el codigo que si esta

Cada una rompe la compilacion:

- `src/main/java/infrastructure/inbound/AccountController.java` — `application.AccountService`: El import application.AccountService usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.
- `src/main/java/application/AccountService.java` — `com.example.reto.domain.model.AccountDto`: El import com.example.reto.domain.model.AccountDto usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.
- `src/main/java/application/AccountService.java` — `com.example.reto.domain.port.AccountRepository`: El import com.example.reto.domain.port.AccountRepository usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.
- `src/main/java/infrastructure/inbound/AccountUpdateController.java` — `application.AccountService`: El import application.AccountService usa un paquete propio del proyecto pero ningun archivo generado declara ese tipo. Falta generar la clase/interfaz, o el import esta mal escrito.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Senior L2

### Brecha de conocimiento
Desarrolla servicios REST que cumplan con los estándares: Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx), manejar los cuatro verbos principales (GET, POST, PUT, DELETE), comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia.

### Misión / candidato
Refuerzo intenso post-IAEVA 40%: dominar completamente REST robustos y escalables

### Datos adicionales
Student scored 40% in IAEVA evaluation on REST services. Needs intensive, hands-on practice on HTTP status codes (1xx, 2xx, 3xx, 4xx, 5xx), REST verbs mastery (GET, POST, PUT, DELETE), PUT vs PATCH distinction, and idempotence principle. This challenge is a deep reinforcement focused on remediation of these exact gaps.

### Reto
- Tema: Construcción de Servicios REST Robustos y Escalables
- Seniority: senior-l2
- Tipo: practical
- Título: Desarrollo de Servicios REST en un Sistema Bancario
- Tiempo estimado: 12 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Implementación de Endpoints Básicos — objetivo: Crear endpoints REST para operaciones básicas de cuentas (consulta de saldo, depósito y retiro). — entregable (NO resolver): Endpoints REST funcionales para consultar saldo, depósito y retiro con manejo adecuado de códigos de estado HTTP.
- Fase 2: Manejo de Verbos REST y Idempotencia — objetivo: Implementar endpoints que utilicen correctamente los verbos REST y demuestren comprensión de la idempotencia. — entregable (NO resolver): Endpoints REST adicionales que utilizan PUT y PATCH para actualizar cuentas, y un endpoint idempotente para transferencias entre cuentas.
- Fase 3: Optimización y Refactorización — objetivo: Optimizar y refactorizar los servicios REST para mejorar su rendimiento y escalabilidad. — entregable (NO resolver): Documentación de las mejoras realizadas y pruebas de aceptación que validen las optimizaciones.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>jakarta.validation</groupId>
            <artifactId>jakarta.validation-api</artifactId>
        </dependency>
        <dependency>
            <groupId>org.hibernate</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>7.4.18.Final</version>
        </dependency>
        <dependency>
            <groupId>org.mapstruct</groupId>
            <artifactId>mapstruct</artifactId>
            <version>1.6.3</version>
        </dependency>
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springdoc</groupId>
            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
            <version>2.10.2</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-aop</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/domain/model/Account.java ===
package domain.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public class Account {
    @NotNull
    private final String id;
    @NotNull
    @Positive
    private double balance;
    @NotNull
    private String accountHolder;
    @NotNull
    private String accountType;

    public Account(String id, double balance, String accountHolder, String accountType) {
        this.id = Objects.requireNonNull(id, "Account ID cannot be null");
        this.balance = balance > 0 ? balance : 0;
        this.accountHolder = Objects.requireNonNull(accountHolder, "Account holder cannot be null");
        this.accountType = Objects.requireNonNull(accountType, "Account type cannot be null");
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public void updateBalance(double newBalance) {
        if (newBalance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = newBalance;
    }

    public void updateAccountHolder(String newAccountHolder) {
        this.accountHolder = Objects.requireNonNull(newAccountHolder, "Account holder cannot be null");
    }

    public void updateAccountType(String newAccountType) {
        this.accountType = Objects.requireNonNull(newAccountType, "Account type cannot be null");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(account.balance, balance) == 0 &&
               id.equals(account.id) &&
               accountHolder.equals(account.accountHolder) &&
               accountType.equals(account.accountType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, balance, accountHolder, accountType);
    }
}

// === ARCHIVO: src/main/java/domain/model/AccountDto.java ===
package domain.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record AccountDto(
    @NotNull String id,
    @NotNull @Positive double balance,
    @NotNull String accountHolder,
    @NotNull String accountType
) {
    public AccountDto {
        Objects.requireNonNull(id, "Account ID cannot be null");
        Objects.requireNonNull(accountHolder, "Account holder cannot be null");
        Objects.requireNonNull(accountType, "Account type cannot be null");
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
    }

    public static AccountDto fromAccount(Account account) {
        return new AccountDto(
            account.getId(),
            account.getBalance(),
            account.getAccountHolder(),
            account.getAccountType()
        );
    }

    public Account toAccount() {
        return new Account(
            this.id,
            this.balance,
            this.accountHolder,
            this.accountType
        );
    }
}

// === ARCHIVO: src/main/java/domain/port/AccountRepository.java ===
package domain.port;

import domain.model.Account;
import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    Optional<Account> findById(String id);
    List<Account> findAll();
    Account save(Account account);
    void deleteById(String id);
}

// === ARCHIVO: src/main/java/domain/port/IdempotencyKeyRepository.java ===
package domain.port;

import java.util.Optional;

public interface IdempotencyKeyRepository {
    boolean existsById(String idempotencyKey);
    void save(String idempotencyKey);
}

// === ARCHIVO: src/main/java/domain/model/AccountNotFoundException.java ===
package domain.model;

public class AccountNotFoundException extends RuntimeException {
    private final String accountId;

    public AccountNotFoundException(String accountId) {
        super("Account with ID " + accountId + " not found");
        this.accountId = accountId;
    }

    public AccountNotFoundException(String accountId, Throwable cause) {
        super("Account with ID " + accountId + " not found", cause);
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }
}

// === ARCHIVO: src/main/java/infrastructure/inbound/AccountController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.inbound;

import application.AccountService;
import domain.model.AccountDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable("id") Long accountId) {
      throw new UnsupportedOperationException("TODO(reto): getBalance");
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(
            @PathVariable("id") Long accountId,
            @Valid @RequestBody DepositRequest request) {
              throw new UnsupportedOperationException("TODO(reto): deposit");
            }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(
            @PathVariable("id") Long accountId,
            @Valid @RequestBody WithdrawRequest request) {
              throw new UnsupportedOperationException("TODO(reto): withdraw");
            }

    public record BalanceResponse(double balance) {}

    public record DepositRequest(@NotNull @Positive BigDecimal amount) {}

    public record WithdrawRequest(@NotNull @Positive BigDecimal amount) {}
}

// === ARCHIVO: src/main/java/application/AccountService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.application;

import com.example.reto.domain.model.AccountDto;
import com.example.reto.domain.port.AccountRepository;

import java.math.BigDecimal;

public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountDto getBalance(Long accountId) {
      throw new UnsupportedOperationException("TODO(reto): getBalance");
    }

    public AccountDto deposit(Long accountId, BigDecimal amount) {
      throw new UnsupportedOperationException("TODO(reto): deposit");
    }

    public AccountDto withdraw(Long accountId, BigDecimal amount) {
      throw new UnsupportedOperationException("TODO(reto): withdraw");
    }
}

// === ARCHIVO: src/main/java/infrastructure/outbound/AccountRepositoryImpl.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.outbound;

import domain.model.Account;
import domain.port.AccountRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface JpaAccountRepository extends JpaRepository<Account, String> {}

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final JpaAccountRepository jpaRepository;

    public AccountRepositoryImpl(JpaAccountRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Account> findById(String id) {
      throw new UnsupportedOperationException("TODO(reto): findById");
    }

    @Override
    public Account save(Account account) {
      throw new UnsupportedOperationException("TODO(reto): save");
    }

    @Override
    public void deleteById(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteById");
    }
}

// === ARCHIVO: src/main/java/infrastructure/inbound/AccountUpdateController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.inbound;

import application.AccountService;
import domain.model.AccountDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountUpdateController {

    private final AccountService accountService;

    public AccountUpdateController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountDto> updateAccount(
            @PathVariable("id") Long accountId,
            @RequestBody AccountDto accountDto) {
              throw new UnsupportedOperationException("TODO(reto): updateAccount");
            }

    @PatchMapping("/{id}")
    public ResponseEntity<AccountDto> patchAccount(
            @PathVariable("id") Long accountId,
            @RequestBody Map<String, Object> updates) {
              throw new UnsupportedOperationException("TODO(reto): patchAccount");
            }
}

// === ARCHIVO: src/main/java/application/TransferService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.AccountDto;
import domain.port.AccountRepository;
import domain.port.IdempotencyKeyRepository;

import java.math.BigDecimal;

public class TransferService {

    private final AccountRepository accountRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    public TransferService(AccountRepository accountRepository, 
                          IdempotencyKeyRepository idempotencyKeyRepository) {
        this.accountRepository = accountRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }

    public AccountDto transfer(Long fromAccountId, Long toAccountId, 
                               BigDecimal amount, String idempotencyKey) {
                                 throw new UnsupportedOperationException("TODO(reto): transfer");
                               }
}

// === ARCHIVO: src/main/java/infrastructure/config/GlobalExceptionHandler.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.config;

import domain.model.AccountNotFoundException;
import domain.model.ErrorResponse;
import domain.model.InsufficientFundsException;
import domain.model.InvalidAmountException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAccountNotFoundException(
            AccountNotFoundException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): handleAccountNotFoundException");
            }

    @ExceptionHandler(InvalidAmountException.class)
    public ResponseEntity<ErrorResponse> handleInvalidAmountException(
            InvalidAmountException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): handleInvalidAmountException");
            }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientFundsException(
            InsufficientFundsException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): handleInsufficientFundsException");
            }
}

// === ARCHIVO: src/main/java/domain/model/InvalidAmountException.java ===
package domain.model;

public class InvalidAmountException extends RuntimeException {
    private final Double amount;

    public InvalidAmountException(String message) {
        super(message);
        this.amount = null;
    }

    public InvalidAmountException(String message, Double amount) {
        super(message);
        this.amount = amount;
    }

    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
        this.amount = null;
    }

    public InvalidAmountException(String message, Double amount, Throwable cause) {
        super(message, cause);
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }
}

// === ARCHIVO: src/main/java/domain/model/InsufficientFundsException.java ===
package domain.model;

public class InsufficientFundsException extends RuntimeException {
    private final String accountId;
    private final Double requestedAmount;
    private final Double availableBalance;

    public InsufficientFundsException(String message) {
        super(message);
        this.accountId = null;
        this.requestedAmount = null;
        this.availableBalance = null;
    }

    public InsufficientFundsException(String message, String accountId) {
        super(message);
        this.accountId = accountId;
        this.requestedAmount = null;
        this.availableBalance = null;
    }

    public InsufficientFundsException(String message, String accountId, Double requestedAmount, Double availableBalance) {
        super(message);
        this.accountId = accountId;
        this.requestedAmount = requestedAmount;
        this.availableBalance = availableBalance;
    }

    public InsufficientFundsException(String message, Throwable cause) {
        super(message, cause);
        this.accountId = null;
        this.requestedAmount = null;
        this.availableBalance = null;
    }

    public String getAccountId() {
        return accountId;
    }

    public Double getRequestedAmount() {
        return requestedAmount;
    }

    public Double getAvailableBalance() {
        return availableBalance;
    }
}

// === ARCHIVO: src/main/java/domain/model/ErrorResponse.java ===
package domain.model;

import java.time.Instant;

public record ErrorResponse(
    Instant timestamp,
    int status,
    String error,
    String message,
    String path
) {
    public ErrorResponse(int status, String error, String message, String path) {
        this(Instant.now(), status, error, message, path);
    }

    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(status, error, message, path);
    }
}

// === ARCHIVO: src/main/java/infrastructure/outbound/IdempotencyKeyRepositoryImpl.java ===
package infrastructure.outbound;

import domain.port.IdempotencyKeyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class IdempotencyKeyRepositoryImpl implements IdempotencyKeyRepository {

    private static final Logger logger = LoggerFactory.getLogger(IdempotencyKeyRepositoryImpl.class);
    
    private final Map<String, IdempotencyKeyRecord> storage;
    private final JpaIdempotencyKeyRepository jpaRepository;

    public IdempotencyKeyRepositoryImpl(JpaIdempotencyKeyRepository jpaRepository) {
        this.storage = new ConcurrentHashMap<>();
        this.jpaRepository = jpaRepository;
        logger.info("IdempotencyKeyRepositoryImpl initialized with JPA repository");
    }

    @Override
    public boolean existsById(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            logger.warn("Attempted to check idempotency with null or blank key");
            return false;
        }
        
        try {
            if (jpaRepository != null) {
                return jpaRepository.existsById(idempotencyKey);
            }
        } catch (Exception e) {
            logger.error("Error checking idempotency key in database: {}", e.getMessage());
        }
        
        return storage.containsKey(idempotencyKey);
    }

    @Override
    public void save(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            logger.warn("Attempted to save null or blank idempotency key");
            throw new IllegalArgumentException("Idempotency key cannot be null or blank");
        }
        
        try {
            if (jpaRepository != null) {
                IdempotencyKeyEntity entity = new IdempotencyKeyEntity();
                entity.setIdempotencyKey(idempotencyKey);
                entity.setCreatedAt(Instant.now());
                jpaRepository.save(entity);
                logger.debug("Idempotency key saved to database: {}", idempotencyKey);
                return;
            }
        } catch (Exception e) {
            logger.error("Error saving idempotency key to database: {}", e.getMessage());
        }
        
        storage.put(idempotencyKey, new IdempotencyKeyRecord(idempotencyKey, Instant.now()));
        logger.debug("Idempotency key saved to in-memory storage: {}", idempotencyKey);
    }

    public void deleteById(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return;
        }
        
        try {
            if (jpaRepository != null) {
                jpaRepository.deleteById(idempotencyKey);
                logger.debug("Idempotency key deleted from database: {}", idempotencyKey);
                return;
            }
        } catch (Exception e) {
            logger.error("Error deleting idempotency key from database: {}", e.getMessage());
        }
        
        storage.remove(idempotencyKey);
        logger.debug("Idempotency key deleted from in-memory storage: {}", idempotencyKey);
    }

    public long count() {
        try {
            if (jpaRepository != null) {
                return jpaRepository.count();
            }
        } catch (Exception e) {
            logger.error("Error counting idempotency keys: {}", e.getMessage());
        }
        return storage.size();
    }

    public record IdempotencyKeyRecord(String idempotencyKey, Instant createdAt) {}

    public interface JpaIdempotencyKeyRepository {
        boolean existsById(String idempotencyKey);
        <S extends IdempotencyKeyEntity> S save(S entity);
        void deleteById(String idempotencyKey);
        long count();
        Optional<IdempotencyKeyEntity> findById(String idempotencyKey);
    }

    public static class IdempotencyKeyEntity {
        private String idempotencyKey;
        private Instant createdAt;

        public String getIdempotencyKey() {
            return idempotencyKey;
        }

        public void setIdempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
        }

        public Instant getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(Instant createdAt) {
            this.createdAt = createdAt;
        }
    }

    @Configuration
    public static class JpaIdempotencyKeyRepositoryConfig {
        
        @Bean
        public JpaIdempotencyKeyRepository jpaIdempotencyKeyRepository() {
            return new JpaIdempotencyKeyRepository() {
                private final Map<String, IdempotencyKeyEntity> db = new ConcurrentHashMap<>();
                
                @Override
                public boolean existsById(String idempotencyKey) {
                    return db.containsKey(idempotencyKey);
                }
                
                @Override
                public <S extends IdempotencyKeyEntity> S save(S entity) {
                    db.put(entity.getIdempotencyKey(), entity);
                    return entity;
                }
                
                @Override
                public void deleteById(String idempotencyKey) {
                    db.remove(idempotencyKey);
                }
                
                @Override
                public long count() {
                    return db.size();
                }
                
                @Override
                public Optional<IdempotencyKeyEntity> findById(String idempotencyKey) {
                    return Optional.ofNullable(db.get(idempotencyKey));
                }
            };
        }
    }
}

// === ARCHIVO: src/main/resources/application.yml ===
spring:
  application:
    name: bank-account-service
  
  profiles:
    active: ${SPRING_PROFILES_ACTIVE:local}
  
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/bankdb}
    username: ${DB_USERNAME:postgres}
    password: ${DB_PASSWORD:postgres}
    driver-class-name: org.postgresql.Driver
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
      pool-name: BankHikariPool
  
  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
    hibernate:
      ddl-auto: ${JPA_DDL_AUTO:validate}
    show-sql: ${JPA_SHOW_SQL:false}
    properties:
      hibernate:
        format_sql: true
        use_sql_comments: false
        jdbc:
          batch_size: 20
        order_inserts: true
        order_updates: true
    
  sql:
    init:
      mode: ${SQL_INIT_MODE:never}
      schema-locations: classpath:schema.sql
      data-locations: classpath:data.sql
      continue-on-error: false

server:
  port: ${SERVER_PORT:8080}
  servlet:
    context-path: /
    encoding:
      charset: UTF-8
      enabled: true
      force: true
  compression:
    enabled: true
    mime-types: application/json,application/xml,text/html,text/xml,text/plain

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
      base-path: /actuator
  endpoint:
    health:
      show-details: when_authorized
      probes:
        enabled: true
  health:
    db:
      enabled: true
    diskspace:
      enabled: true
      threshold: 10485760

springdoc:
  api-docs:
    path: /api-docs
    enabled: true
  swagger-ui:
    path: /swagger-ui.html
    enabled: true
    operationsSorter: method
    tagsSorter: alpha
    tryItOutEnabled: true

logging:
  level:
    root: ${LOG_LEVEL_ROOT:INFO}
    com.example: ${LOG_LEVEL_APP:DEBUG}
    org.springframework.web: INFO
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  file:
    name: logs/application.log
    max-size: 10MB
    max-history: 30

app:
  cors:
    allowed-origins: ${CORS_ALLOWED_ORIGINS:http://localhost:3000,http://localhost:8080}
    allowed-methods: GET,POST,PUT,PATCH,DELETE,OPTIONS
    allowed-headers: "*"
    allow-credentials: true
    max-age: 3600
  
  transfer:
    max-amount: ${TRANSFER_MAX_AMOUNT:100000}
    min-amount: ${TRANSFER_MIN_AMOUNT:0.01}
    daily-limit: ${TRANSFER_DAILY_LIMIT:500000}
  
  idempotency:
    ttl-hours: ${IDEMPOTENCY_TTL_HOURS:24}
    cleanup-interval-hours: ${IDEMPOTENCY_CLEANUP_INTERVAL_HOURS:6}

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.example.reto",
    "com.example.reto.domain",
    "com.example.reto.application",
    "com.example.reto.infrastructure"
})
@EnableJpaRepositories(basePackages = "com.example.reto.infrastructure.outbound")
@EnableTransactionManagement
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

// === ARCHIVO: src/main/java/adapter/controller/AccountController.java ===
package adapter.controller;

import domain.model.Account;
import domain.model.AccountDto;
import domain.model.AccountNotFoundException;
import domain.port.AccountRepository;
import domain.port.IdempotencyKeyRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accountRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    public AccountController(AccountRepository accountRepository, IdempotencyKeyRepository idempotencyKeyRepository) {
        this.accountRepository = accountRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> accounts = accountRepository.findAll().stream()
                .map(AccountDto::fromAccount)
                .toList();
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable String id) {
        return accountRepository.findById(id)
                .map(account -> ResponseEntity.ok(AccountDto.fromAccount(account)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(
            @Valid @RequestBody AccountDto accountDto,
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey) {
        
        if (idempotencyKey != null && idempotencyKeyRepository.existsById(idempotencyKey)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Account account = accountDto.toAccount();
        Account savedAccount = accountRepository.save(account);

        if (idempotencyKey != null) {
            idempotencyKeyRepository.save(idempotencyKey);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(AccountDto.fromAccount(savedAccount));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountDto> updateAccount(
            @PathVariable String id,
            @Valid @RequestBody AccountDto accountDto) {
        
        return accountRepository.findById(id)
                .map(existingAccount -> {
                    Account updatedAccount = new Account(
                            id,
                            accountDto.balance(),
                            accountDto.accountHolder(),
                            accountDto.accountType()
                    );
                    Account savedAccount = accountRepository.save(updatedAccount);
                    return ResponseEntity.ok(AccountDto.fromAccount(savedAccount));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AccountDto> patchAccount(
            @PathVariable String id,
            @RequestBody Map<String, Object> updates) {
        
        return accountRepository.findById(id)
                .map(existingAccount -> {
                    if (updates.containsKey("balance")) {
                        existingAccount.updateBalance((Double) updates.get("balance"));
                    }
                    if (updates.containsKey("accountHolder")) {
                        existingAccount.updateAccountHolder((String) updates.get("accountHolder"));
                    }
                    if (updates.containsKey("accountType")) {
                        existingAccount.updateAccountType((String) updates.get("accountType"));
                    }
                    Account savedAccount = accountRepository.save(existingAccount);
                    return ResponseEntity.ok(AccountDto.fromAccount(savedAccount));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String id) {
        if (!accountRepository.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        accountRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleAccountNotFound(AccountNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}
```
