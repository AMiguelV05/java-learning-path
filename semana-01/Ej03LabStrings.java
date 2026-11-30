import java.util.Scanner;

public class Ej03LabStrings {
    static String invertir(String s){
        // Con caracteres como emojis esto falla debido a que cuentan como dos char y cada char es de 16 bits,
        // java lo guarda como dos char y con mi método el par queda al revés; reverse() ya soluciona esto.
        StringBuilder invertir = new StringBuilder();
        for(int i = s.length()-1; i >= 0; i--){
            invertir.append(s.charAt(i));
        }
        return invertir.toString();
    }

    static boolean esPalindromo(String s){
        s = s.replace(" ", "").toLowerCase();
        for(int i = 0; i < s.length()/2; i++){
            if(s.charAt(i) != s.charAt(s.length()-1-i)){
                return false;
            }
        }
        return true;
    }

    static int contarVocales(String s){
        int contador = 0;
        String vocales = "aeiouáéíóúü";
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            if (vocales.indexOf(c) >= 0) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa la string a evaluar: ");

        String s = sc.nextLine();

        System.out.printf("Cadena invertida: %s%n", invertir(s));
        System.out.printf("Numero de vocales: %d%n", contarVocales(s));
        System.out.printf("Es palindromo: %b%n", esPalindromo(s));

        // Inicio de experimento
        String a = "hola";
        String b = "hola";
        String c = new String("hola");
        System.out.println(a==b);
        System.out.println(a==c);
        System.out.println(a.equals(c));

        sc.close();
    }
}


/*Bajo el capó
* ¿Por qué String es inmutable en Java?
* Es inmutable para garantizar seguridad, evitar problemas en multihilo, optimizar memoria y
* permitir que hashCode() sea fiable.
* Permite usar String como URL o rutas de archivo sin riesgo de que se modifiquen en otros puntos del programa
* Evita que un hilo cambie el contenido de un String usado por otro.
* No hay riesgo de condiciones de carrera ni de lecturas parciales.
* Java reutiliza cadenas idénticas en un área especial de memoria.
* La inmutabilidad asegura que compartir un String no afecte a otros objetos que lo usan
* HashMap y otros mapas usan String como clave.
* Al no cambiar, el hashCode() puede calcularse una vez y guardarse sin riesgo de que se rompa la consistencia del mapa.
*
* ¿Por qué a == b da true?
* Se debe precisamente al String pool, cuando el JVM detecta la declaración de una string idéntica a una que ya se había
* declarado, el JVM retorna la referencia de la string que ya existía, lo que reduce la creación de objetos y
* optimiza el uso de memoria.
* ¿Por qué a == c es false?
* Se debe a la forma en que es declarada "c", la palabra reservada "new" crea una nueva instancia
* asignando memoria en tiempo de ejecución (queda en el heap y no en el String Pool).
* Predicciones:
* a==b: true -> Acerté
* a==c: false -> Acerté
* a.equals(c): true -> Acerté
*
* Puntos importantes:
* Para contraseñas se usa char[] y no String, porque String es inmutable:
* no puedes borrarla, y queda en memoria hasta que actúe el recolector de basura.
* La inmutabilidad sí protege rutas y URL: nadie puede cambiarlas después de que las validaste.
* */
