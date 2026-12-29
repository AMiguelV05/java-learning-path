# Semana 2 · Programación Orientada a Objetos

📘 **Antes de empezar:** lee la Clase 2 (artifact) o abre `../clases/clase-02-poo.html`. Recorre los **3 escenarios del simulador de memoria** y haz el quiz.

## Reglas (las mismas, más una)
- Escribes tú el código, predices antes de ejecutar y pruebas los casos difíciles antes de pedir revisión.
- Un archivo **por clase**. Desde esta semana, cada ejercicio va en su propia carpeta: `semana-02/ej01/`, `semana-02/ej02/`…
- **Nuevo:** `public static void main(String[] args)` completo, siempre. 😉
- Commits atómicos: `feat`, `fix`, `refactor`, `docs`, `test`. En minúsculas y sin punto final.

## 🧠 Carril de algoritmos (empieza esta semana: 30 min diarios)
Un problema por día en LeetCode, **en Java**. Todos se resuelven con lo que ya sabes (arreglos, Strings, ciclos):

| Día | Problema | Conexión |
|---|---|---|
| 1 | [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Tu `invertir`, pero **sin** memoria extra (O(1)) |
| 2 | [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Tu `esPalindromo`, pero ignorando signos de puntuación |
| 3 | [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Como el min/max del ejercicio 2, en una sola pasada |
| 4 | [704. Binary Search](https://leetcode.com/problems/binary-search/) | Cuidado con `(lo + hi) / 2` (ejercicio 4) |
| 5 | [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Técnica de *two pointers* |
| 6 | [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Two pointers desde el final |

Guarda cada solución en la carpeta `leetcode/` (en la raíz del repo, marcada como **Sources Root**), una clase por problema: `leetcode/P0344ReverseString.java`. Adentro va el método tal como lo envías a LeetCode, más un `main` con tus casos de prueba, un comentario de complejidad y el porcentaje de LeetCode. (No uses `Solution.java`: si todos se llaman igual, chocan al compilar.) Si en 25 minutos no sale, ve la solución, entiéndela y **reescríbela sin verla al día siguiente**.

---

## Ejercicio 1 · Polimorfismo "a mano" primero (`ej01/`)
Regla de oro del plan: antes de usar la herramienta, sufre el problema que resuelve.

**Parte A, sin polimorfismo:**
1. Crea `enum TipoFigura { CIRCULO, RECTANGULO }`.
2. Crea una clase `FiguraSwitch` con `TipoFigura tipo` y los campos `radio`, `ancho`, `alto`.
3. Métodos `area()` y `perimetro()` que usen un `switch (tipo)` para decidir la fórmula.
4. Ahora **agrega `TRIANGULO`** (con 3 lados; área con la fórmula de Herón). **Cuenta cuántos lugares del código tuviste que modificar** y anótalo.

**Parte B, con polimorfismo:**
1. Crea `abstract class Figura` con `abstract double area()` y `abstract double perimetro()`.
2. Crea `Circulo` y `Rectangulo` que hereden de `Figura`, cada una con **solo sus** campos.
3. En `main`, un `Figura[]` con varias figuras y un ciclo que imprima el área de todas.
4. **Agrega `Triangulo`.** ¿Cuántas clases existentes tuviste que modificar esta vez?

**Responde en un comentario:** compara las dos cuentas. ¿Qué pasa en la parte A si hay 10 métodos con `switch` y alguien olvida actualizar uno? Investiga el **principio abierto/cerrado** (la "O" de SOLID) y explícalo con tus propias palabras.

## Ejercicio 2 · Encapsulamiento: la batería del ESP32 (`ej02/`)
Clase `Bateria`:
- `private final int capacidadMah` (por ejemplo 2000) y `private int cargaMah`.
- El constructor **valida** que la capacidad sea > 0. Si no, `throw new IllegalArgumentException(...)`.
- `void consumir(int mah)` y `void cargar(int mah)`: nunca puede quedar menos de 0 ni más de la capacidad. Valida que `mah` no sea negativo.
- `double getPorcentaje()` calcula el porcentaje. **No** guardes el porcentaje en un campo: piensa por qué sería mala idea tenerlo duplicado.
- `boolean estaBaja()` → `true` si está por debajo del 15%.
- Sobrescribe `toString()` → `Bateria[1500/2000 mAh, 75.0%]`.
- **Sin setters.** El único modo de cambiar la carga es `consumir` y `cargar`.

En `main`, prueba los casos normales y al menos **3 casos inválidos**. Para ver el mensaje de cada error sin que se detenga el programa:
```java
try {
    new Bateria(-5);
} catch (IllegalArgumentException e) {
    System.out.println("Error esperado: " + e.getMessage());
}
```
(El `try/catch` lo vemos a fondo en la semana 3. Por ahora úsalo así para tus pruebas.)

## Ejercicio 3 · `equals` y `hashCode`: el experimento (`ej03/`)
Clase `Coordenada` con `double latitud` y `double longitud` (guarda la de tu casa o la de CUCEI).

**Predice antes de cada paso** qué imprime `set.contains(new Coordenada(20.65, -103.32))` después de hacer `set.add(new Coordenada(20.65, -103.32))`:
1. **Sin** sobrescribir nada. `HashSet` se importa de `java.util`; solo usa `add` y `contains`.
2. Sobrescribiendo **solo `equals`**.
3. Sobrescribiendo **`equals` y `hashCode`**. Usa `Objects.hash(latitud, longitud)`.
4. Bórralo todo y conviértela en `record Coordenada(double latitud, double longitud)`. ¿Qué pasa ahora?

**Bajo el capó:** explica por qué el paso 2 falla. ¿Qué hace `HashSet` **antes** de llamar a `equals`? Pista: es la trampa #2 de la clase. (En la semana 3 vas a construir tu propia tabla hash y lo vas a ver desde adentro.)

---

## 🚀 Sábado · Telemetría IoT v0.1 (proyecto de portafolio)
Este va en **su propio repo**, fuera de esta carpeta: por ejemplo `Desktop/telemetria-iot`. Créalo en IntelliJ: **New Project → Java**, sin sistema de build por ahora (Maven llega en la semana 5). Repo en GitHub: `telemetria-iot`.

### El modelo (paquete `telemetria`)
| Tipo | Qué es | Detalles |
|---|---|---|
| `enum Unidad` | `CELSIUS`, `PORCENTAJE`, `LUX` | Cada una con su símbolo (`"°C"`, `"%"`, `"lx"`) |
| `record Lectura` | `sensorId`, `valor`, `unidad`, `timestampMillis` | Usa `System.currentTimeMillis()` |
| `abstract class Sensor` | Base de todos los sensores | `id` (validado, no vacío), `ubicacion`, `unidad`, `rangoMin`, `rangoMax` |
| `SensorTemperatura` | DHT22: -40 a 80 °C | Simula valores con `java.util.Random` alrededor de 24 °C |
| `SensorHumedad` | 0 a 100 % | Alrededor de 55 % |
| `SensorLuz` | 0 a 10000 lx | Alrededor de 300 lx |
| `interface Alertable` | `boolean hayAlerta(Lectura l)` | La implementan `SensorTemperatura` (> 35 °C) y `SensorHumedad` (> 80 %), **no** la de luz |
| `class Esp32` | El dispositivo | `mac` y un **arreglo** `Sensor[]` (composición). Método `Lectura[] leerTodos()` |

### El diseño clave: *Template Method*
```java
// En Sensor:
protected abstract double medir();          // cada hijo simula su propia medición

public final Lectura leer() {               // final: los hijos NO pueden cambiarlo
    double valor = medir();
    // 1. valida que valor esté en [rangoMin, rangoMax]; si no, lanza excepción
    // 2. construye y regresa la Lectura
}
```
**Bajo el capó:** explica en tu README por qué `leer()` es `final` y `medir()` es `protected abstract`. ¿Qué podría salir mal si un hijo pudiera sobrescribir `leer()`? Investiga el patrón **Template Method**.

### `MainHashMap`
1. Crea un `Esp32` con un sensor de cada tipo.
2. Haz 5 rondas de `leerTodos()` e imprime cada lectura con su unidad.
3. Para cada lectura, si el sensor **es** `Alertable` y hay alerta, imprime `⚠️ ALERTA`. Pista: `if (sensor instanceof Alertable a)` es *pattern matching*, de Java 16+.

### Entregables del repo
- `README.md` con: qué es el proyecto, **un diagrama de clases** (puede ser en texto o con [Mermaid](https://mermaid.js.org/syntax/classDiagram.html), que GitHub dibuja solo), cómo ejecutarlo y tu respuesta del Template Method.
- `.gitignore` (el mismo de este repo).
- Commits atómicos: uno por clase o por grupo lógico.

---

## ✅ Checklist de la semana
- [ ] Clase 2 leída, simulador recorrido y quiz hecho
- [ ] 6 problemas de LeetCode
- [ ] Ejercicio 1: switch vs. polimorfismo + principio abierto/cerrado
- [ ] Ejercicio 2: `Bateria` encapsulada con 3 casos inválidos
- [ ] Ejercicio 3: experimento `equals`/`hashCode`/`record`
- [ ] Telemetría IoT v0.1 en su propio repo, con README y diagrama
