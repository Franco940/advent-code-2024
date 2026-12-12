package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class Day24Solution {
    private Map<String, Integer> valoresIniciales;
    private List<String[]> compuertas;

    public Day24Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        Map<String, Integer> valores = new HashMap<>(valoresIniciales);
        boolean cambio = true;

        while(cambio){
            cambio = false;

            for(String[] compuerta : compuertas){
                if(valores.containsKey(compuerta[3]) || !valores.containsKey(compuerta[0]) || !valores.containsKey(compuerta[2])){
                    continue;
                }

                int a = valores.get(compuerta[0]);
                int b = valores.get(compuerta[2]);
                int resultado = switch(compuerta[1]){
                    case "AND" -> a & b;
                    case "OR" -> a | b;
                    default -> a ^ b;
                };

                valores.put(compuerta[3], resultado);
                cambio = true;
            }
        }

        long numero = 0;

        for(Map.Entry<String, Integer> entrada : valores.entrySet()){
            if(entrada.getKey().startsWith("z") && entrada.getValue() == 1){
                numero |= 1L << Integer.parseInt(entrada.getKey().substring(1));
            }
        }

        return numero;
    }

    public String resolverParte2(){
        String ultimaZ = "z00";

        for(String[] compuerta : compuertas){
            if(compuerta[3].startsWith("z") && compuerta[3].compareTo(ultimaZ) > 0){
                ultimaZ = compuerta[3];
            }
        }

        TreeSet<String> sospechosos = new TreeSet<>();

        for(String[] compuerta : compuertas){
            String operacion = compuerta[1];
            String salida = compuerta[3];
            boolean entradasXY = esEntrada(compuerta[0]) && esEntrada(compuerta[2]);
            boolean primerBit = compuerta[0].endsWith("00") && compuerta[2].endsWith("00");

            if(salida.startsWith("z") && !operacion.equals("XOR") && !salida.equals(ultimaZ)){
                sospechosos.add(salida);
            }

            if(operacion.equals("XOR") && !salida.startsWith("z") && !entradasXY){
                sospechosos.add(salida);
            }

            if(operacion.equals("XOR") && entradasXY && !primerBit && !alimenta(salida, "XOR")){
                sospechosos.add(salida);
            }

            if(operacion.equals("AND") && !primerBit && !alimenta(salida, "OR")){
                sospechosos.add(salida);
            }
        }

        return String.join(",", sospechosos);
    }

    private boolean esEntrada(String cable){
        return cable.startsWith("x") || cable.startsWith("y");
    }

    private boolean alimenta(String cable, String operacion){
        for(String[] compuerta : compuertas){
            if(compuerta[1].equals(operacion) && (compuerta[0].equals(cable) || compuerta[2].equals(cable))){
                return true;
            }
        }

        return false;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        valoresIniciales = new HashMap<>();
        compuertas = new ArrayList<>();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(linea.contains(":")){
                    String[] partes = linea.split(":");
                    valoresIniciales.put(partes[0].trim(), Integer.parseInt(partes[1].trim()));
                }else if(linea.contains("->")){
                    String[] partes = linea.replace("->", " ").trim().split("\\s+");
                    compuertas.add(partes);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
