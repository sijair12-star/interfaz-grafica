import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

public class hashtable {

    public static void main(String[] args) {
 
        Hashtable<String, String> diccionario = new Hashtable<>();

 
        diccionario.put("nombre", "Juan");
        diccionario.put("edad", "30");
        diccionario.put("ciudad", "Madrid");
        diccionario.put("profesion", "Ingeniero");

        System.out.println("Hashtable inicial: " + diccionario);

 
        String nombre = diccionario.get("nombre");
        System.out.println("El nombre es: " + nombre);

        // 4. Iterar sobre todos los pares clave-valor usando entrySet()
        System.out.println("\nContenido completo de la Hashtable:");
        Set<Map.Entry<String, String>> entradas = diccionario.entrySet();
        for (Map.Entry<String, String> entrada : entradas) {
            String clave = entrada.getKey();
            String valor = entrada.getValue();
            System.out.println(clave + ": " + valor);
        }

     boolean tieneEdad = diccionario.containsKey("edad");
        System.out.println("\n¿La Hashtable contiene la clave 'edad'? " + tieneEdad);

        boolean tieneMalaga = diccionario.containsValue("Málaga");
        System.out.println("¿La Hashtable contiene el valor 'Málaga'? " + tieneMalaga);


        diccionario.remove("profesion");
        System.out.println("\nHashtable después de eliminar 'profesion': " + diccionario);

        // 7. Obtener el tamaño de la Hashtable
        int numeroElementos = diccionario.size();
        System.out.println("Número de elementos: " + numeroElementos);

        // 8. Eliminar todos los elementos con clear()
        diccionario.clear();
        System.out.println("Hashtable después de clear(): " + diccionario);
        System.out.println("¿La Hashtable está vacía? " + diccionario.isEmpty());
    }
}