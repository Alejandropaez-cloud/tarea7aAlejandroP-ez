package tarea7aalejandropáez;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Main {



    // ── 1. Leer el CSV y crear lista de objetos Vehiculo ──────────────────
    public static List<Vehiculo> leerVehiculos(String ruta) throws IOException {
        List<Vehiculo> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(ruta));
        
        String linea;
        br.readLine(); // saltar la primera línea (cabecera)
        
        while ((linea = br.readLine()) != null) {
            String[] campos = linea.split(",");
            Vehiculo v = new Vehiculo(
                campos[0],  // make
                campos[1],  // model
                Integer.parseInt(campos[2]),  // year
                campos[3],  // vin
                campos[4],  // color
                campos[5]   // licensePlate
            );
            lista.add(v);
        }
        br.close();
        return lista;
    }

    // ── 2. Fabricantes de coches Pink de 2007 (sin streams) ───────────────
    public static Set<String> fabricantesPink2007(List<Vehiculo> lista) {
        Set<String> resultado = new HashSet<>();
        for (Vehiculo v : lista) {
            if (v.color().equals("Pink") && v.anio() == 2007) {
                resultado.add(v.marca());
            }
        }
        return resultado;
    }

    // ── 3. Lo mismo pero con Streams ──────────────────────────────────────
    public static Set<String> fabricantesPink2007Stream(List<Vehiculo> lista) {
        return lista.stream()
            .filter(v -> v.color().equals("Pink") && v.anio() == 2007)
            .map(Vehiculo::marca)
            .collect(Collectors.toSet());
    }

    // ── 4. Número de coches por color (sin streams) ───────────────────────
    public static Map<String, Integer> cochesPorColor(List<Vehiculo> lista) {
        Map<String, Integer> mapa = new TreeMap<>();
        for (Vehiculo v : lista) {
            mapa.put(v.color(), mapa.getOrDefault(v.color(), 0) + 1);
        }
        return mapa;
    }

    // ── 5. Lo mismo pero con Streams ──────────────────────────────────────
    public static Map<String, Long> cochesPorColorStream(List<Vehiculo> lista) {
        return lista.stream()
            .collect(Collectors.groupingBy(
                Vehiculo::color,
                TreeMap::new,
                Collectors.counting()
            ));
    }

    // ── 6. Guardar el mapa en un fichero CSV ──────────────────────────────
    public static void guardarMapaCSV(Map<String, ?> mapa, String nombreFichero) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombreFichero));
        for (Map.Entry<String, ?> entrada : mapa.entrySet()) {
            bw.write(entrada.getKey() + "," + entrada.getValue());
            bw.newLine();
        }
        bw.close();
        System.out.println("Fichero guardado: " + nombreFichero);
    }

    
    public static void main(String[] args) throws IOException {

        // 1. Leer CSV y mostrar lista
        List<Vehiculo> vehiculos = leerVehiculos("vehiculos.csv");
        System.out.println("=== LISTA DE VEHÍCULOS ===");
        vehiculos.forEach(System.out::println);

        // 2. Fabricantes Pink 2007 sin streams
        System.out.println("\n=== FABRICANTES PINK 2007 (sin streams) ===");
        Set<String> pink = fabricantesPink2007(vehiculos);
        System.out.println(pink);

        // 3. Fabricantes Pink 2007 con streams
        System.out.println("\n=== FABRICANTES PINK 2007 (con streams) ===");
        Set<String> pinkStream = fabricantesPink2007Stream(vehiculos);
        System.out.println(pinkStream);

        // 4. Coches por color sin streams
        System.out.println("\n=== COCHES POR COLOR (sin streams) ===");
        Map<String, Integer> porColor = cochesPorColor(vehiculos);
        porColor.forEach((color, cantidad) -> System.out.println(color + ": " + cantidad));

        // 5. Coches por color con streams
        System.out.println("\n=== COCHES POR COLOR (con streams) ===");
        Map<String, Long> porColorStream = cochesPorColorStream(vehiculos);
        porColorStream.forEach((color, cantidad) -> System.out.println(color + ": " + cantidad));

        // 6. Guardar en CSV
        guardarMapaCSV(porColorStream, "colores_resultado.csv");
    }

    }
    

