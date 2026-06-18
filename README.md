#  AI-Audit B2B - Analizador Inteligente de Documentos

**AI-Audit B2B** es un SaaS empresarial diseñado para optimizar la auditoría de documentos legales, facturas y contratos[cite: 41, 43]. [cite_start]Mediante una interfaz de escritorio de alto rendimiento, las empresas pueden cargar documentos pesados para que un motor de Inteligencia Artificial extraiga automáticamente datos críticos, cláusulas de riesgo y métricas financieras, almacenándolos de manera estructurada.

---

##  Stack Tecnológico
* ]**Lenguaje:** Java 17+ (Aprovechando programación orientada a objetos moderna).
* **Interfaz Gráfica:** Java Swing diseñado estrictamente por código puro (sin editores visuales de arrastrar y soltar).
* **Estilo Visual:** FlatLaf (Look & Feel moderno con soporte de Modo Oscuro nativo).
* **Base de Datos:** MySQL / PostgreSQL para la persistencia relacional multiusuario.
* **Gestor de Proyectos:** Maven.

---

##  Arquitectura del Sistema (MVC + Service Layer)
El proyecto implementa una arquitectura desacoplada para garantizar la mantenibilidad y escalabilidad del código:

1. ]**Model (Capa de Datos):** Entidades puras y clases DAO (Data Access Object) encargadas de la persistencia y conectividad mediante JDBC seguro.
2. **View (Interfaz de Usuario):** Paneles modulares de Swing encargados exclusivamente de la renderización visual y captura de eventos.
3. **Controller (Lógica de Intermediación):** Puentes de control que gestionan el flujo entre los inputs del usuario, validaciones y llamadas de datos.
4. **Service (Capa de Integración de IA):** Capa dedicada al consumo síncrono/asíncrono de APIs de Inteligencia Artificial y parseo de respuestas JSON.

---

##  Características Destacadas
* **Prevención de Vulnerabilidades:** Uso estricto de `PreparedStatement` para mitigar ataques de Inyección SQL (SQL Injection).
* **Seguridad y Privacidad:** Aislamiento de variables de entorno y llaves de API mediante políticas estrictas en `.gitignore`.
* **Gestión Eficiente de Recursos:** Implementación del patrón de diseño **Singleton** para centralizar y reutilizar una única instancia de conexión a la base de datos.
