# 📋 To-Do App con Arquitectura Hexagonal

Una aplicación completa de tareas pendientes construida con **Java, Spring Boot y React*, siguiendo buenas prácticas de diseño como **arquitectura hexagonal**, microservicios.
El desarrollo de eventos en tiempo real con Kafka está en desarrollo.

---

## ✨ Características

- ✅ **Backend en Java** con Spring Boot.
- ✅ **Frontend en React** para una experiencia dinámica.
- ✅ **Arquitectura hexagonal**: separación clara entre dominio, puertos y adaptadores.
- ✅ Comunicación entre microservicios con **OpenFeign**.
- ✅ Eventos en tiempo real con **Apache Kafka** (notificaciones al crear tareas , en proceso).
- ✅ Base de datos relacional con **MySQL**.
- ✅ API REST completamente funcional.
- ✅ Diseño responsive y fácil de usar.

---

## 🛠️ Tecnologías utilizadas

| Capa | Tecnología |
|------|-----------|
| Backend | Java 17, Spring Boot, Spring Web, Spring Data JPA |
| Frontend | React, HTML, CSS, JavaScript |
| Comunicación | REST, OpenFeign, Apache Kafka |
| Base de datos | MySQL |
| Despliegue | Docker, GitHub Pages (frontend) |
| Otros | Maven, CORS, Lombok |

## 🧩 Arquitectura

| Frontend |<----->| Backend API |
| (React) | POST | (Spring Boot) |
+------------------+ +------------------+
↓
+------------------+
| MySQL DB |
+------------------+
↓
+------------------+
| Apache Kafka |
| (eventos: tarea creada) |
+------------------+
