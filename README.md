# Selenium Automation Framework (Java + TestNG + Allure)
 Descripción

Este proyecto es un framework de automatización de pruebas UI desarrollado con 'Selenium WebDriver, Java y TestNG**, aplicando el patrón  y Page Object Model (POM)

Incluye ejecución de pruebas automatizadas para diferentes módulos del sistema, así como generación de reportes con **Allure** y ejecución por grupos (Smoke y Regression).
------------------------------------------
## Tecnologías utilizadas

- Java 25
- Selenium WebDriver 4
- TestNG
- Maven
- Allure Reports
- GitHub Actions (CI/CD)
- Page Object Model (POM)

------------------------------------------
## Estructura del proyecto

src
└── test
├── java
│ ├── com.store.pages # Page Object Model (Pages)
│ ├── com.store.tests # Casos de prueba
│ ├── com.store.utils # BaseTest y utilidades

-----------------------------------------------

##  Casos de prueba automatizados

### Registro de usuarios
- TC_Register_01_success → Registro exitoso
- TC_Register_02_empty_fields → Validación de campos vacíos
- TC_Register_03_invalid_email → Email inválido
- TC_Register_04_weak_password → Contraseña débil
- TC_Register_05_duplicate_email → Email duplicado

### Login
- Casos de login exitoso y validaciones (implementados)

### Order
- ## ⚠️ Problemas 

- El flujo de **Order** no está completamente automatizado en esta versión del proyecto.

### Estado actual:
Se desarrollaron tanto el **OrderPage** como el **OrderTest**, sin embargo el flujo completo no quedó finalizado ni estable para su ejecución end-to-end.

### Motivo:
Durante la implementación se presentaron dificultades como:
- Complejidad del flujo con múltiples pasos dependientes
- Elementos dinámicos en la interfaz
- Problemas de sincronización en algunos puntos del proceso

Por este motivo, el flujo de Order quedó parcialmente implementado y fuera del pipeline de ejecución automática, mientras se continúa su mejora en futuras iteraciones del proyecto.
pero se hizo con gran esfuerzo 😔

## 🧪 Data Driven Testing (Solo Ejemplos)

El proyecto incluye ejemplos de implementación de pruebas basadas en datos utilizando:

- TestNG DataProvider
- Archivos CSV como fuente de datos
- Validación con base de datos (estructura preparada como ejemplo)

⚠️ Nota: No todos estos enfoques fueron aplicados en los tests principales, 
pero están incluidos como parte del diseño del framework y buenas prácticas de automatización.

Seguire practicando para lograr el objetivo

### Ejecutar todas las pruebas
```bash
CMD

mvn clean test

allure serve allure-reports

