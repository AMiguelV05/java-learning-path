# Plan de aprendizaje: Java → prácticas profesionales

**Inicio:** 17 nov 2026 · **Meta:** entrar a prácticas ~marzo 2027 · **Ritmo:** ~2 h/día, lunes a sábado

## La idea en una frase

Mientras las empresas revisan tu solicitud (dic–feb), aprendes Java, practicas los problemas que te van a poner en las entrevistas y construyes **un proyecto real** que une lo que te gusta: IoT, nube y datos.

## Regla de oro: primero a mano, luego la herramienta

Antes de usar cualquier herramienta que haga "magia", la construyes en versión mini, a mano, para entender qué hace por dentro. Cada clase trae una sección **"Bajo el capó"**.

| Antes de usar… | …construyes a mano |
|---|---|
| `ArrayList` / `HashMap` | Tu propia lista dinámica y tu tabla hash |
| Spring Boot (servidor web) | Un servidor HTTP mínimo con `ServerSocket`: lees el request a mano y escribes la respuesta |
| Inyección de dependencias de Spring | Conectas tus objetos a mano en `main` y ves el problema que Spring resuelve |
| JPA / Hibernate | SQL directo con JDBC: conexión, `PreparedStatement`, transacciones |
| Docker | Corres la app "a pelo" en una VM Linux y ves todo lo que Docker te ahorra |
| MQTT / HTTP desde el ESP32 | Lees el tráfico con Wireshark/curl para ver los bytes reales |

Al final debes poder contestar en una entrevista **"¿y eso cómo funciona por dentro?"** de cualquier cosa que hayas usado. Usar IA no está prohibido, pero en este plan **primero lo entiendes y después la usas**.

## Rutina diaria (2 h)

| Bloque | Tiempo | Qué haces |
|---|---|---|
| 🧠 Algoritmos | 30 min | Un problema de estructuras de datos en Java (a partir de la semana 2) |
| 📘 Tema / clase | 30–45 min | Lees la clase interactiva del tema y tomas apuntes |
| 🛠️ Práctica | 45–60 min | Ejercicios cortos del tema o avance del proyecto |
| **Sábado** | 2 h | Avance del proyecto grande + revisión de código conmigo |

## El proyecto grande: **Telemetría IoT**

Un sistema que recibe lecturas de sensores (temperatura, humedad, etc.), las guarda, detecta valores raros y las muestra. Crece contigo durante todo el plan:

1. **v0.1:** app de consola en Java puro (modelo de clases, POO)
2. **v0.2:** colecciones, streams, lectura/escritura de archivos CSV, pruebas con JUnit
3. **v0.3:** API REST con Spring Boot
4. **v0.4:** base de datos (PostgreSQL u Oracle Database Free)
5. **v0.5:** Docker + GitHub Actions (CI)
6. **v0.6:** despliegue en **Oracle Cloud Free Tier** (sí, de Oracle, a propósito 😉)
7. **v1.0:** un **ESP32 real** enviando datos a tu API + detección de anomalías

Al final tienes en GitHub un proyecto que puedes explicar de punta a punta en una entrevista: hardware, backend, base de datos, contenedores y nube.

---

## Fases (calendario reajustado el 12 dic 2026)

> **Qué cambió respecto al original:** la semana 1 tomó dos semanas (incluyó configurar el entorno), así que todo se recorrió. Las dos semanas de entrevistas de fiestas se juntaron en una sola, y árboles y grafos pasaron al carril diario de LeetCode. El plan terminaba el **13 de marzo**, una semana después de lo previsto.
>
> **Ajuste por viaje (12 dic):** del 14 de diciembre al 9 de enero el ritmo es ligero: **1 h al día, de lunes a viernes** (3 días de tema o proyecto y 2 de LeetCode), con el sábado libre o para ponerse al día. Las semanas 3 y 4 duran dos semanas cada una, y los patrones de la semana 5 pasan al carril de LeetCode. El plan termina el **20 de marzo**. Si el regreso es después del 9 de enero, se recorre.
>
> **Regla:** si te llaman a una entrevista en cualquier momento, **se pausa el plan** y se prepara esa entrevista específica (la empresa, el tipo de preguntas y un simulacro).

### Fase 1 · Java desde C++ y Python (semanas 1–2)
| Semana | Fechas | Temas | Entregable |
|---|---|---|---|
| 1 | 16–30 nov | Instalar JDK 25 + IntelliJ, JVM/JDK/JRE, tipos, `String`, control de flujo, métodos, arreglos, `Scanner` | Ejercicios semana 1 ✅ |
| 2 | 1–12 dic | **POO:** clases, encapsulamiento, constructores, `static`, herencia, interfaces, polimorfismo, `record`, `enum` | Telemetría v0.1 (modelo de clases) |

#### Semana 2, día por día (7–12 dic)
| Día | 🧠 LeetCode (30 min) | 🛠️ Tema / proyecto (90 min) |
|---|---|---|
| **Lun 7** | 26 · Remove Duplicates | Ej. 1 parte A: figuras con `switch` |
| **Mar 8** | 88 · Merge Sorted Array | Ej. 1 parte B: polimorfismo + principio abierto/cerrado |
| **Mié 9** | 283 · Move Zeroes | Ej. 2: `Bateria` encapsulada |
| **Jue 10** | 167 · Two Sum II | Ej. 3: experimento `equals`/`hashCode`/`record` |
| **Vie 11** | 977 · Squares of a Sorted Array | **Telemetría:** repo, `Unidad`, `Lectura`, `Sensor` y sus 3 hijos |
| **Sáb 12** | Reescribir de memoria uno que te costó | **Telemetría:** `Esp32`, `Alertable`, `MainHashMap`, README con diagrama |

### Fase 2 · Java "de empresa" (semanas 3–4)
| Semana | Fechas | Temas | Entregable |
|---|---|---|---|
| 3 | 14–26 dic 🎄 | Excepciones, genéricos, colecciones (`List`, `Map`, `Set`, `Deque`) + **tu propio HashMap** | Two Sum en O(n) |
| 4 | 28 dic–9 ene 🎆 | Lambdas, Streams, `Optional`, archivos (NIO) | Telemetría v0.2 |

### Fase 3 · Entrevistas técnicas (semana 5, repartida)
Ya no ocupa una semana propia. Los patrones (two pointers, sliding window, hash maps, pilas) se ven en el carril diario de LeetCode, y el simulacro en inglés se junta con los de la semana 15.

### Fase 4 · Herramientas y backend con Spring Boot (semanas 6–10)
| Semana | Fechas | Temas | Entregable |
|---|---|---|---|
| 6 | 11–16 ene | Maven, JUnit 5, Git en equipo (ramas, PR, rebase, conventional commits) | v0.2 con pruebas y ramas |
| 7 | 18–23 ene | Servidor HTTP a mano → HTTP, REST, Spring Boot, inyección de dependencias | v0.3: primeros endpoints |
| 8 | 25–30 ene | Validación, manejo de errores, capas (controller/service/repository) | v0.3 completa |
| 9 | 1–6 feb | SQL, JDBC → JPA/Hibernate, PostgreSQL / Oracle DB Free | v0.4 |
| 10 | 8–13 feb | Pruebas de integración, documentación con OpenAPI/Swagger | v0.4 con pruebas |

### Fase 5 · Nube e IoT (semanas 11–13)
| Semana | Fechas | Temas | Entregable |
|---|---|---|---|
| 11 | 15–20 feb | Docker, docker-compose, GitHub Actions | v0.5 |
| 12 | 22–27 feb | Oracle Cloud Free Tier: VM, redes, despliegue | v0.6 en línea |
| 13 | 1–6 mar | ESP32 → HTTP/MQTT → tu API | v1.0 con hardware |

### Fase 6 · Pulir y destacar (semanas 14–15)
| Semana | Fechas | Temas |
|---|---|---|
| 14 | 8–13 mar | Concurrencia básica (hilos, `ExecutorService`), detección de anomalías, README profesional |
| 15 | 15–20 mar | Revisión de CV y GitHub, simulacros de entrevista (técnica + conductual en inglés) |

---

## Carril de algoritmos (30 min diarios desde la semana 2)
- 1 problema por día en LeetCode o NeetCode, **siempre en Java**.
- Orden: arreglos y hashing → two pointers → sliding window → pila → búsqueda binaria → listas ligadas → árboles → grafos → programación dinámica básica. Árboles y grafos se ven aquí, en el carril diario.
- Si en 25 min no sale, ves la solución, la entiendes y **la vuelves a escribir sin verla al día siguiente**.

## Progreso
- [x] **Semana 1** (16–30 nov): Clase 1 · JDK 25 + IntelliJ · Git/GitHub configurado · ejercicios 1–5 con code review. Tomó 2 semanas en vez de 1 (incluyó configurar el entorno y aprender commits atómicos).
- [x] **Semana 2** (1–12 dic): Clase 2 POO ✅ · LeetCode 344, 125, 121, 704, 26 ✅ (faltan 88, 283, 167, 977) · Ej. 1 ✅ · Ej. 2 y 3 · Telemetría IoT v0.1
