package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day19Solution {
    private List<String> toallas;
    private List<String> disenios;

    public Day19Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public int resolverParte1(){
        int posibles = 0;

        for(String disenio : disenios){
            if(formasDeArmar(disenio) > 0){
                posibles++;
            }
        }

        return posibles;
    }

    public long resolverParte2(){
        long total = 0;

        for(String disenio : disenios){
            total += formasDeArmar(disenio);
        }

        return total;
    }

    private long formasDeArmar(String disenio){
        long[] formas = new long[disenio.length() + 1];
        formas[0] = 1;

        for(int i = 0; i < disenio.length(); i++){
            if(formas[i] == 0){
                continue;
            }

            for(String toalla : toallas){
                if(disenio.startsWith(toalla, i)){
                    formas[i + toalla.length()] += formas[i];
                }
            }
        }

        return formas[disenio.length()];
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        toallas = new ArrayList<>();
        disenios = new ArrayList<>();

        try {
            List<String> lineas = Files.readAllLines(archivo.toPath());

            for(String toalla : lineas.get(0).split(",")){
                toallas.add(toalla.trim());
            }

            for(int i = 1; i < lineas.size(); i++){
                if(!lineas.get(i).isBlank()){
                    disenios.add(lineas.get(i).trim());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
