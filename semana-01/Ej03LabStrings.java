import java.util.Arrays;
import java.util.Scanner;

public class Ej03LabStrings {
    static String invertir(String s){
        StringBuilder invertir = new StringBuilder();
        for(int i = s.length()-1; i >= 0; i--){
            invertir.append(s.charAt(i));
        }
        return invertir.toString();
    }

    static boolean esPalindromo(String s){
        s = s.replaceAll(" ", "").toLowerCase();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) != s.charAt(s.length()-1-i)){
                return false;
            }
        }
        return true;
    }

    static int contarVocales(String s){
        int contador = 0;
        Character[] vocales = {'a', 'e', 'i', 'o', 'u'};
        System.out.println(s.length());
        for (int i = 0; i < s.length(); i++) {
            if (Arrays.asList(vocales).contains(Character.toLowerCase(s.charAt(i)))) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa la string a evaluar: ");

        String s = sc.nextLine();

        System.out.println(invertir(s));
        System.out.println(contarVocales(s));
        System.out.println(esPalindromo(s));

        // Inicio de experimento
        String a = "hola";
        String b = "hola";
        String c = new String("hola");
        System.out.println(a==b);
        System.out.println(a==c);
        System.out.println(a.equals(c));
    }
}


/*Bajo el capó
* ¿Por qué String es inmutable en Java?
* Es inmutable para garantizar seguridad, evitar problemas en multihilo, optimizar memoria y
* permitir que hashCode() sea fiable.
* Permite usar String como contraseñas, URL o rutas de archivo sin riesgo de que se modifiquen en otros puntos del programa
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
* */
