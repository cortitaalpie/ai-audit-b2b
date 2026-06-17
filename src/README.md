#  AI-Audit B2B - Analizador Inteligente de Documentos

[cite_start]**AI-Audit B2B** es un SaaS empresarial diseñado para optimizar la auditoría de documentos legales, facturas y contratos[cite: 41, 43]. [cite_start]Mediante una interfaz de escritorio de alto rendimiento, las empresas pueden cargar documentos pesados para que un motor de Inteligencia Artificial extraiga automáticamente datos críticos, cláusulas de riesgo y métricas financieras, almacenándolos de manera estructurada[cite: 39, 43].

---

##  Stack Tecnológico
* [cite_start]**Lenguaje:** Java 17+ (Aprovechando programación orientada a objetos moderna)[cite: 7, 75].
* [cite_start]**Interfaz Gráfica:** Java Swing diseñado estrictamente por código puro (sin editores visuales de arrastrar y soltar)[cite: 8].
* [cite_start]**Estilo Visual:** FlatLaf (Look & Feel moderno con soporte de Modo Oscuro nativo)[cite: 32, 33].
* [cite_start]**Base de Datos:** MySQL / PostgreSQL para la persistencia relacional multiusuario[cite: 48, 49, 78].
* [cite_start]**Gestor de Proyectos:** Maven[cite: 76].

---

##  Arquitectura del Sistema (MVC + Service Layer)
[cite_start]El proyecto implementa una arquitectura desacoplada para garantizar la mantenibilidad y escalabilidad del código[cite: 14, 59]:

1. [cite_start]**Model (Capa de Datos):** Entidades puras y clases DAO (Data Access Object) encargadas de la persistencia y conectividad mediante JDBC seguro[cite: 15, 21, 59].
2. [cite_start]**View (Interfaz de Usuario):** Paneles modulares de Swing encargados exclusivamente de la renderización visual y captura de eventos[cite: 16, 17, 61].
3. [cite_start]**Controller (Lógica de Intermediación):** Puentes de control que gestionan el flujo entre los inputs del usuario, validaciones y llamadas de datos[cite: 18, 19, 62].
4. [cite_start]**Service (Capa de Integración de IA):** Capa dedicada al consumo síncrono/asíncrono de APIs de Inteligencia Artificial y parseo de respuestas JSON[cite: 60].

---

##  Características Destacadas (Valor para el Portafolio)
* [cite_start]**Prevención de Vulnerabilidades:** Uso estricto de `PreparedStatement` para mitigar ataques de Inyección SQL (SQL Injection)[cite: 65, 695].
* [cite_start]**Seguridad y Privacidad:** Aislamiento de variables de entorno y llaves de API mediante políticas estrictas en `.gitignore`[cite: 82, 833].
* [cite_start]**Gestión Eficiente de Recursos:** Implementación del patrón de diseño **Singleton** para centralizar y reutilizar una única instancia de conexión a la base de datos[cite: 31, 672].