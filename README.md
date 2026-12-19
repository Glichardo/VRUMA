# Vruma — Plataforma de Gestión y Mantenimiento de Vehículos

**Proyecto de Fin de Grado — 2º DAM (Desarrollo de Aplicaciones Multiplataforma)**

> **Vruma** es una aplicación multiplataforma (Android / Web) para gestionar vehículos y su mantenimiento, basada en un modelo de datos genérico capaz de representar diferentes motorizaciones, componentes y reglas de mantenimiento sin depender de lógica rígida en el código, con soporte para futuras integraciones externas (datos de matrícula, OBD-II y diagnóstico asistido).

---

## 1. El Problema

No todos los vehículos tienen los mismos componentes ni requieren los mismos mantenimientos:

* **Peugeot 508 SW 1.6 e-HDi (Diésel, 2010):** aceite de motor, filtro de aceite, filtro de aire, filtro de combustible, correa de distribución, embrague, batería de 12 V, etc.
* **Toyota Celica (Gasolina):** aceite, filtros, bujías, distribución... (no tiene sentido asignarle componentes propios de un diésel).
* **Toyota Prius (Híbrido):** combinación de motor de combustión, sistema eléctrico y batería híbrida.
* **BMW i4 (Eléctrico):** batería de alta tensión (HV), motor eléctrico, sistema de refrigeración, frenos, neumáticos y batería de 12 V (no tiene aceite de motor convencional, bujías ni filtro de combustible).

**Qué queremos evitar:**
Diseñar una clase `Vehicle` rígida con atributos fijos (`oil`, `sparkPlugs`, `timingBelt`, `fuelFilter`) o llenar el código de condicionales como:
```text
if (vehicle == Peugeot508) ...
if (fuelType == DIESEL) showFuelFilter();
```

---

## 2. Principio Fundamental de Diseño

La aplicación separa estrictamente el **código** de los **datos**:

* **Código:** Maneja conceptos genéricos (usuario, vehículo real, configuración técnica, componente, regla de mantenimiento, intervención, gasto, etc.).
* **Datos (Base de Datos):** Define qué componentes y qué reglas de mantenimiento corresponden a cada configuración técnica.

### Modelo Conceptual

Es clave distinguir entre la **configuración técnica** (la ficha de fábrica) y el **vehículo real del usuario** (la unidad concreta):

```text
Usuario
  └── Vehículo del usuario (matrícula, kilometraje, historial, gastos, averías)
        └── Configuración técnica (marca, modelo, carrocería, año, motor, combustible, potencia)
              └── Componentes (aceite, bujías, batería HV, etc.)
                    └── Reglas de mantenimiento (intervalo km, meses, inspecciones)
```

*Dos usuarios pueden tener exactamente la misma configuración (ej. Peugeot 508 SW 1.6 e-HDi 112 CV de 2010), pero vehículos reales distintos con matrículas, kilometrajes e historiales independientes.*

### Componentes Dinámicos y Estados

Cada relación `Configuración <-> Componente` no es un simple booleano, sino que contempla estados explícitos para evitar confusiones:

* `APLICABLE`
* `NO_APLICABLE` (ej. bujías en un BMW eléctrico)
* `DESCONOCIDO`
* `NO_CONFIGURADO`

### Ejemplo de Cálculo de Mantenimiento

1. El usuario añade su `Peugeot 508 SW 1.6 e-HDi` (kilometraje actual: `289.421 km`).
2. La configuración tiene asociado el componente `Aceite motor` con la regla: `cada 20.000 km o 12 meses`.
3. El usuario registra un `Cambio de aceite` a los `270.000 km`.
4. El sistema calcula automáticamente: **Próximo cambio a los 290.000 km (faltan 579 km)**.

*El cálculo lo realiza la lógica genérica leyendo los datos de la BD; no existe código específico para Peugeot.*

---

## 3. Arquitectura y Stack Tecnológico

La arquitectura está pensada para desacoplar la lógica de negocio del cliente (Android / Web):

```text
  [ App Android (MD3) ]   [ Frontend Web (Opcional) ]
            \                       /
             └─────── REST API ────┘
                         │
                 ┌───────▼───────┐
                 │  Spring Boot  │
                 │  Controllers  │
                 │   Services    │
                 │ Repositories  │
                 └───────┬───────┘
                         │
                   JPA / Hibernate
                         │
                 ┌───────▼───────┐
                 │     MySQL     │
                 └───────────────┘
```

### Tecnologías Principales
* **Backend:** Java, Spring Boot, Maven, Spring Data JPA / Hibernate, REST API, Lombok, Log4j.
* **Base de datos:** MySQL.
* **Frontend / Diseño:** Android (siguiendo **Material Design 3**), prototipado en **Figma**.
* **Control de versiones y entorno:** Git, IntelliJ IDEA.

---

## 4. Roadmap y Alcance (Por Niveles)

Para asegurar que el proyecto es realista y entregable a tiempo, dividimos el desarrollo en tres fases. **El proyecto se considera finalizado y defendible con el Nivel 1.**

### Nivel 1 — MVP Obligatorio
* Gestión de usuarios (autenticación/autorización).
* Catálogo inicial representativo (diésel, gasolina, híbrido y eléctrico).
* Alta de vehículos reales y actualización de kilometraje.
* Componentes dinámicos y asociación `Configuración → Componentes`.
* Reglas básicas de mantenimiento (por km, tiempo e inspección).
* Registro de intervenciones realizadas e historial.
* Recordatorios y cálculo de próximos mantenimientos.
* Registro básico de gastos.
* Panel de administración básico para ampliar componentes, reglas y configuraciones sin tocar código.

### Nivel 2 — Ampliaciones Importantes
* Gestión de repostajes y cálculo de consumo (`L/100 km`, `€/100 km`).
* Estadísticas y gráficos (coste por km, gasto anual, por categorías, frecuencia de averías).
* Gestión específica de neumáticos (eje, marca, modelo, medida, índice de carga/velocidad, km).
* Registro de ITV (fecha, resultado, defectos, próxima cita).
* Adjuntar documentos y facturas (PDF/imágenes) y exportación de datos (CSV/PDF).

### Nivel 3 — Ampliaciones Avanzadas (Opcionales)
* **Búsqueda/validación opcional por matrícula española:** Flujo manual o mediante proveedor externo (`VehicleDataProvider` / `VehicleImportService`) que compare los datos introducidos por el usuario con un registro externo. *No se depende de una API libre de la DGT; la app funciona perfectamente sin matrícula.*
* **Integración OBD-II:** Lectura de PIDs en tiempo real (RPM, temperatura, velocidad, carga) y almacenamiento de códigos DTC (ej. `P0949`).
* **Asistente de diagnóstico (informativo):** Sistema basado en reglas (`DTC + síntomas + datos del vehículo → posibles causas`).

---

## 5. Criterio de Éxito y Casos de Prueba

El diseño será correcto si podemos dar de alta y gestionar vehículos radicalmente distintos únicamente **insertando datos en MySQL**, sin crear nuevas clases Java (`BMWElectricVehicle`, etc.):

1. **Diésel:** Peugeot 508 SW 1.6 e-HDi (y/o VW Golf TDI)
2. **Gasolina:** Toyota Celica
3. **Híbrido:** Toyota Prius
4. **Eléctrico:** BMW i4

---

## 6. Próximos Pasos del Equipo

1. Revisar críticamente el alcance y validar el MVP.
2. Definir entidades exactas, cardinalidades y crear el **modelo Entidad-Relación (E-R)**.
3. Validar el E-R sobre los 4 casos de prueba (diésel, gasolina, híbrido, eléctrico).
4. Diseñar el script SQL de **MySQL** y datos de prueba (`seed`).
5. Definir los endpoints de la **API REST** (Swagger / OpenAPI).
6. Diseñar pantallas principales en **Figma (Material Design 3)**.
7. Comenzar la implementación en **Spring Boot** y **Android**.
