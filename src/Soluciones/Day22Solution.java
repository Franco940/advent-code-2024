package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day22Solution {
    private static final int NUMEROS_POR_DIA = 2000;
    private static final long PODA = 16777216;

    private List<Long> secretosIniciales;

    public Day22Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        long total = 0;

        for(long secreto : secretosIniciales){
            for(int i = 0; i < NUMEROS_POR_DIA; i++){
                secreto = siguiente(secreto);
            }

            total += secreto;
        }

        return total;
    }

    public long resolverParte2(){
        long[] bananasPorSecuencia = new long[19 * 19 * 19 * 19];
        int[] ultimoComprador = new int[bananasPorSecuencia.length];
        int comprador = 0;

        for(long secreto : secretosIniciales){
            comprador++;
            int precioAnterior = (int) (secreto % 10);
            int secuencia = 0;

            for(int i = 0; i < NUMEROS_POR_DIA; i++){
                secreto = siguiente(secreto);
                int precio = (int) (secreto % 10);
                int cambio = precio - precioAnterior + 9;

                secuencia = (secuencia * 19 + cambio) % bananasPorSecuencia.length;
                precioAnterior = precio;

                if(i >= 3 && ultimoComprador[secuencia] != comprador){
                    ultimoComprador[secuencia] = comprador;
                    bananasPorSecuencia[secuencia] += precio;
                }
            }
        }

        long mejor = 0;

        for(long bananas : bananasPorSecuencia){
            mejor = Math.max(mejor, bananas);
        }

        return mejor;
    }

    private long siguiente(long secreto){
        secreto = ((secreto * 64) ^ secreto) % PODA;
        secreto = ((secreto / 32) ^ secreto) % PODA;
        secreto = ((secreto * 2048) ^ secreto) % PODA;

        return secreto;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        secretosIniciales = new ArrayList<>();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(!linea.isBlank()){
                    secretosIniciales.add(Long.parseLong(linea.trim()));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
