import java.util.HashMap;
import java.util.Map; // Importar Map.Entry para iterar

public class hashmap {

    public static void main(String[] args) {
        // 1. Crear un HashMap con clave String y valor Integer
        Map<String, Integer> inventario = new HashMap<>();

        // 2. Agregar elementos (pares clave-valor)
        inventario.put("Manzanas", 50);
        inventario.put("Plátanos", 75);
        inventario.put("Naranjas", 30);

        // 3. Acceder a un valor usando su clave
        System.out.println("Cantidad de plátanos: " + inventario.get("Plátanos")); // Salida: 75

        // 4. Eliminar un elemento
        inventario.remove("Naranjas");

        // 5. Iterar sobre el HashMap para mostrar todos los elementos
        System.out.println("\nInventario completo:");
        for (Map.Entry<String, Integer> entrada : inventario.entrySet()) {
            String producto = entrada.getKey();
            Integer cantidad = entrada.getValue();
            System.out.println(producto + " --> " + cantidad);
        }
        // Salida:
        // Manzanas --> 50
        // Plátanos --> 75
    }
}