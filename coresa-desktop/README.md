# CORESA Desktop

Aplicación de escritorio del sistema POS CORESA desarrollada con JavaFX y Spring Boot.

## Módulo desarrollado
Login e ingreso al menú principal.

## Usuarios de prueba

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | 1234 | ADMINISTRADOR |
| cajero | 1234 | CAJERO |

## Requisitos

- JDK 21
- Maven 3.9 o superior

## Ejecución

Desde la carpeta `coresa-desktop`, ejecutar:

```bash
mvn clean javafx:run
```

## Uso offline

La primera vez Maven necesita descargar las dependencias de Spring Boot y JavaFX.
Después de descargarlas, se puede ejecutar en modo offline con:

```bash
mvn -o javafx:run
```

También se puede preparar el proyecto para uso offline con:

```bash
mvn dependency:go-offline
```

## Estructura por capas

```text
src/main/java/com/coresa
├── App.java
├── CoresaApplication.java
├── config
├── controller
├── model
├── repository
└── service
```

```text
src/main/resources/com/coresa
├── view
└── css
```
