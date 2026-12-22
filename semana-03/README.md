# Semana 3 · Excepciones, genéricos y colecciones

📘 **Antes de empezar:** lee la Clase 3 (artifact) o abre `../clases/clase-03-excepciones-genericos-colecciones.html`. Recorre los **2 simuladores** y haz el quiz. Está pensada para 2 sesiones.

## Reglas (las mismas)
- Escribes tú el código, predices antes de ejecutar y pruebas los casos difíciles antes de pedir revisión.
- Cada ejercicio en su carpeta: `semana-03/ej01/`, `semana-03/ej02/`…
- Commits atómicos, y **cada commit compila por sí solo**.
- Ritmo ligero: 1 h por sesión. Si un ejercicio toma dos sesiones, está bien.

## 🧠 Carril de algoritmos (2 por semana)
| Problema | Conexión |
|---|---|
| [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | El `HashSet` que ya usaste en `Esp32` |
| [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Contar con un `Map` |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | El ejercicio 4 de esta semana |
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Una pila con `Deque` |

## Ejercicio 1 · Tres formas de fallar (`ej01/`)
Un modelo pequeño, sin tocar `iot-telemetry`:
1. Interfaz `Fuente` con `double leer()`. Crea una implementación que funcione y otra que siempre lance `IllegalStateException`.
2. Escribe tres métodos que reciban una `List<Fuente>`:
   - `leerTodoONada`: si una falla, la excepción se propaga.
   - `leerLasQuePuedas`: salta las que fallan y devuelve las demás.
   - `leerConReporte`: devuelve las lecturas buenas **y** qué fuentes fallaron. Tú diseñas el tipo de retorno.
3. Prueba los tres con: todas bien, falla la del medio, fallan todas y lista vacía.

**Responde en un comentario:** ¿cuál usarías en `Esp32.readAll()` y por qué? ¿En qué sistema preferirías "todo o nada"? Tu respuesta se implementa en la v0.2.

## Ejercicio 2 · Tu propia lista dinámica (`ej02/`)
Clase genérica `MiLista<T>` con un arreglo interno. **No uses `ArrayList`.**
- `void agregar(T elemento)`, `T obtener(int indice)`, `T eliminar(int indice)`, `int tamano()`.
- Empieza con capacidad 4 y **duplica** cuando se llene.
- Un índice inválido lanza `IndexOutOfBoundsException` con el índice y el tamaño en el mensaje.

**Bajo el capó:**
- `new T[4]` no compila. ¿Cómo lo resuelves, y por qué el compilador te muestra un *warning*?
- Al eliminar, ¿qué queda en la última posición del arreglo? ¿Qué opina de eso el recolector de basura?
- ¿Por qué duplicar y no crecer de 10 en 10? Cuenta cuántas copias se hacen al agregar 1000 elementos con cada estrategia.

## Ejercicio 3 · Tu propio HashMap (`ej03/`) ⭐
El ejercicio principal. Clase `MiHashMap<K, V>` con encadenamiento. **No uses `HashMap` ni `HashSet`.**

Hazlo por etapas, con un commit en cada una:
1. **`put` y `get`** con 16 cubetas fijas. Si la clave ya existe, reemplaza el valor.
2. **`containsKey`, `remove` y `size`.** Al eliminar, prueba el primero, uno del medio y el último de la misma cubeta.
3. **Crecimiento** al superar el 75 %.

**Antes de programar, responde:**
- ¿Qué guarda cada nodo?
- `hashCode()` puede ser negativo. ¿Qué pasa si usas `%` para calcular el índice?
- Al crecer, ¿por qué no basta con copiar el arreglo?
- ¿Aceptas una clave `null`? Decide y documéntalo en el Javadoc.

**Casos que deben pasar:** `"Aa"` y `"BB"` (mismo hash) conviven · reemplazar no aumenta `size` · 1000 claves siguen ahí después de crecer · `get` de una clave inexistente · tu `CoordenadaRecord` como clave.

## Ejercicio 4 · Two Sum en O(n) (`ej04/`)
En el ejercicio 5 de la semana 1 escribiste cómo lo resolverías con un `HashMap`. Ahora impleméntalo:
1. Primero con `java.util.HashMap`.
2. Después cambia **solo** la línea donde lo creas y su tipo para usar tu `MiHashMap`. ¿Sigue funcionando?

**Responde:** ¿qué ganaste y qué pagaste frente a la versión O(n²)? Con `[3, 3]` y objetivo 6, ¿importa si buscas antes o después de guardar?

## ✅ Checklist de la semana
- [ ] Clase 3 leída, simuladores recorridos y quiz hecho
- [ ] Ejercicio 1: tres formas de fallar y tu decisión para `readAll()`
- [ ] Ejercicio 2: `MiLista<T>`
- [ ] Ejercicio 3: `MiHashMap<K, V>` ⭐
- [ ] Ejercicio 4: Two Sum en O(n), también con tu mapa
- [ ] LeetCode: 217, 242, 1 y 20
