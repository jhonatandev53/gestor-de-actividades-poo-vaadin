# 🌿 Gestor de Actividades — Spring Boot & Vaadin Flow

Aplicación web full-stack desarrollada en **Java** utilizando **Spring Boot** y **Vaadin Flow** bajo una arquitectura por capas (**Model–View–Service**) y principios de **Programación Orientada a Objetos (POO)**. Permite registrar, filtrar en tiempo real y gestionar el estado de actividades académicas y personales mediante una interfaz reactiva con diseño en paleta **verde esmeralda**.

---

## 👥 Equipo de Desarrollo

* **Dainer**
* **Melany**
* **Jhonatan**

---

## ✨ Características Principales

* **Gestión Polimórfica de Actividades:** Soporte para distintos tipos de tareas (`Estudio` con atributo de *materia* y `Personal` con atributo de *prioridad*) tratadas de forma unificada mediante herencia e interfaces.
* **Formulario Adaptativo:** Cambio dinámico de etiquetas y sugerencias (`Materia` vs. `Prioridad`) según el tipo de actividad seleccionado.
* **Validación y Notificaciones en Tiempo Real:** Control de campos vacíos con mensajes emergentes (`Notification`) antes de procesar el registro.
* **Búsqueda Instantánea:** Filtrado dinámico por título tecla a tecla (`ValueChangeMode.EAGER`) sin recargar la página.
* **Tabla Interactiva (`Grid`):** Visualización estructurada de tareas con resumen polimórfico, estado (`Pendiente` / `Completada`) y acción directa para marcar actividades como completadas.
* **Diseño Personalizado (UI/UX):** Tema visual en tonos verde esmeralda con degradados modernos, estados `:hover` interactivos y alto contraste.

---

## 🛠️ Stack Tecnológico

| Tecnología | Versión / Detalle | Rol en el Proyecto |
| :--- | :--- | :--- |
| **Java** | Java 25 (Amazon Corretto) | Lenguaje principal y modelado orientado a objetos |
| **Spring Boot** | `4.1.2` | Contenedor IoC, inyección de dependencias y servidor Tomcat embebido |
| **Vaadin Flow** | `25.3.5` | Construcción de interfaz web reactiva en Java puro |
| **CSS3** | `@CssImport("./styles.css")` | Estilización personalizada en paleta verde esmeralda |
| **Maven** | Wrapper incluido (`mvnw`) | Gestión de dependencias y ciclo de construcción |

---

## 🏗️ Arquitectura del Proyecto

El código fuente sigue una separación clara de responsabilidades bajo el patrón **Model–View–Service**:

```text
src/main/
├── frontend/
│   └── styles.css                  # Hoja de estilos personalizada (degradados esmeralda y estados hover)
├── java/com/example/
│   ├── Application.java            # Punto de entrada de Spring Boot
│   ├── model/
│   │   ├── Gestionable.java        # Interfaz con el contrato de gestión de estado
│   │   ├── Actividad.java          # Clase base abstracta (encapsulamiento y método polimórfico)
│   │   ├── TareaEstudio.java       # Especialización para tareas académicas (materia)
│   │   └── TareaPersonal.java      # Especialización para tareas personales (prioridad)
│   ├── service/
│   │   └── ActividadService.java   # Lógica de negocio (@Service): registro, listado y búsqueda
│   └── views/
│       └── MainView.java           # Vista principal (@Route("")) y componentes reactivos en Vaadin
└── resources/
    └── application.properties      # Configuración de la aplicación


ENLACE DEL VIDEO: https://youtu.be/2DvS_8EMbas
