package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day25Solution {
    private List<int[]> cerraduras;
    private List<int[]> llaves;
    private int alto;

    public Day25Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public int resolverParte1(){
        int pares = 0;

        for(int[] cerradura : cerraduras){
            for(int[] llave : llaves){
                boolean encaja = true;

                for(int columna = 0; columna < cerradura.length; columna++){
                    if(cerradura[columna] + llave[columna] > alto){
                        encaja = false;
                        break;
                    }
                }

                if(encaja){
                    pares++;
                }
            }
        }

        return pares;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        cerraduras = new ArrayList<>();
        llaves = new ArrayList<>();

        try {
            List<String> bloque = new ArrayList<>();

            for(String linea : Files.readAllLines(archivo.toPath())){
                if(linea.isBlank()){
                    procesarBloque(bloque);
                    bloque = new ArrayList<>();
                }else{
                    bloque.add(linea.trim());
                }
            }

            procesarBloque(bloque);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void procesarBloque(List<String> bloque){
        if(bloque.isEmpty()){
            return;
        }

        alto = bloque.size();
        int[] alturas = new int[bloque.get(0).length()];

        for(String fila : bloque){
            for(int columna = 0; columna < fila.length(); columna++){
                if(fila.charAt(columna) == '#'){
                    alturas[columna]++;
                }
            }
        }

        if(bloque.get(0).startsWith("#")){
            cerraduras.add(alturas);
        }else{
            llaves.add(alturas);
        }
    }
}
