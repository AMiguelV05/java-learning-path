package ej03;

import java.util.HashSet;

public class Main {
    public static void probar(Object c1, Object c2) {
        HashSet<Object> set = new HashSet<>();

        System.out.println(c1 == c2);
        System.out.println(c1.equals(c2));
        System.out.println(c1.hashCode() == c2.hashCode());
        set.add(c1);
        System.out.println(set.contains(c2));
        set.add(c2);
        System.out.println(set.size());
        System.out.println(c1);
    }

    public static void main(String[] args) {
        Coordenada c1 = new Coordenada(20.65, -103.32);
        Coordenada c2 = new Coordenada(20.65, -103.32);

        CoordenadaRecord cR1 = new CoordenadaRecord(20.65, -103.32);
        CoordenadaRecord cR2 = new CoordenadaRecord(20.65, -103.32);
        System.out.println("Prueba con implementación a mano:");
        probar(c1, c2);
        System.out.println("Prueba utilizando Record:");
        probar(cR1, cR2);
    }
}

/*
 * El paso 2 falla porque HashSet utiliza primero hashCode() para verificar en qué cubeta debe buscar el elemento
 * y después utiliza equals().
 *
 * Si no sobrescribes hashCode, ¿de dónde sale el número de cada objeto?
 * De la implementación que se hereda de Object. Proporciona un valor hash asociado a la identidad del objeto.
 * Entonces, ¿equals se llega a ejecutar en el paso 2?
 * Cuándo dos objetos tienen hashes diferentes, HashSet no los compara mediante equals(). Aun así la instrucción si se
 * ejecuta y devuelve un resultado.
 * */
