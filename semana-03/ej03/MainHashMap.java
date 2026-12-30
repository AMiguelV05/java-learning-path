package ej03;

public class MainHashMap {
    private record Coordenada(double latitud, double longitud) { }

    public static void main(String[] args) {
        MiHashMap<String, Integer> hashMap = new MiHashMap<>();
        hashMap.put("Aa", 1);
        hashMap.put("BB", 2);
        System.out.println(hashMap.get("Aa"));
        System.out.println(hashMap.get("BB"));
        hashMap.put("Aa", 10);
        System.out.println(hashMap.get("Aa"));
        System.out.println(hashMap.get("BB"));
        hashMap.put("tmp-01", 5);
        System.out.println(hashMap.get("tmp-01"));
        System.out.println(hashMap.get("nada"));
        try {
            hashMap.put(null, 1);
            System.out.println("No debería imprimir");
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // size al reemplazar: 4 put válidos, pero uno reemplaza "Aa"
        System.out.println("\nsize");
        System.out.println("size con un reemplazo (3): " + hashMap.size());

        // Eliminar el primero con nodos detrás.
        System.out.println("\nremove: primero");
        MiHashMap<String, Integer> first = new MiHashMap<>();
        first.put("BBBB", 1);
        first.put("AaBB", 2);
        first.put("AaAa", 3);
        System.out.println("remove AaAa (3): " + first.remove("AaAa"));
        System.out.println("get AaBB (2): " + first.get("AaBB"));
        System.out.println("get BBBB (1): " + first.get("BBBB"));
        System.out.println("get AaAa (null): " + first.get("AaAa"));
        System.out.println("size (2): " + first.size());

        // Eliminar el de en medio
        System.out.println("\nremove: en medio");
        MiHashMap<String, Integer> middle = new MiHashMap<>();
        middle.put("BBBB", 1);
        middle.put("AaBB", 2);
        middle.put("AaAa", 3);
        System.out.println("remove AaBB (2): " + middle.remove("AaBB"));
        System.out.println("get AaAa (3): " + middle.get("AaAa"));
        System.out.println("get BBBB (1): " + middle.get("BBBB"));
        System.out.println("get AaBB (null): " + middle.get("AaBB"));
        System.out.println("size (2): " + middle.size());

        // containsKey
        System.out.println("\ncontainsKey");
        MiHashMap<String, Integer> contains = new MiHashMap<>();
        contains.put("tmp-01", 5);
        contains.put("x", null);
        System.out.println("existe (true): " + contains.containsKey("tmp-01"));
        System.out.println("no existe (false): " + contains.containsKey("nada"));
        System.out.println("get x (null): " + contains.get("x"));
        System.out.println("valor null (true): " + contains.containsKey("x"));
        contains.remove("tmp-01");
        System.out.println("eliminada (false): " + contains.containsKey("tmp-01"));

        // resize
        System.out.println("\nresize");
        MiHashMap<String, Integer> big = new MiHashMap<>();
        for (int i = 0; i < 1000; i++) {
            big.put("k" + i, i);
        }
        int missing = 0;
        for (int i = 0; i < 1000; i++) {
            Integer value = big.get("k" + i);
            if (value == null || value != i) {
                missing++;
            }
        }
        System.out.println("claves perdidas (0): " + missing);
        System.out.println("size (1000): " + big.size());
        big.put("k500", -1);
        System.out.println("reemplazo (-1): " + big.get("k500"));
        System.out.println("size (1000): " + big.size());
        System.out.println("remove k999 (999): " + big.remove("k999"));
        System.out.println("size (999): " + big.size());

        // record como clave: se busca con otro objeto que tiene los mismos datos
        System.out.println("\nrecord como clave");
        MiHashMap<Coordenada, String> places = new MiHashMap<>();
        Coordenada saved = new Coordenada(20.65, -103.32);
        Coordenada same = new Coordenada(20.65, -103.32);
        Coordenada other = new Coordenada(19.43, -99.13);

        places.put(saved, "Guadalajara");
        System.out.println("mismo objeto (false): " + (saved == same));
        System.out.println("get con otro objeto (Guadalajara): " + places.get(same));
        System.out.println("coordenada distinta (null): " + places.get(other));

        places.put(same, "GDL");
        System.out.println("reemplazo (GDL): " + places.get(saved));
        System.out.println("size (1): " + places.size());
    }
}
