package ej03;

public class MainHashMap {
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
    }
}
