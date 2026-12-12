package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day13Solution {
    private static final long CORRECCION = 10000000000000L;

    private List<long[]> maquinas;

    public Day13Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        return totalFichas(0);
    }

    public long resolverParte2(){
        return totalFichas(CORRECCION);
    }

    private long totalFichas(long correccion){
        long total = 0;

        for(long[] maquina : maquinas){
            long ax = maquina[0];
            long ay = maquina[1];
            long bx = maquina[2];
            long by = maquina[3];
            long premioX = maquina[4] + correccion;
            long premioY = maquina[5] + correccion;

            long determinante = ax * by - ay * bx;

            if(determinante == 0){
                continue;
            }

            long numeradorA = premioX * by - premioY * bx;
            long numeradorB = ax * premioY - ay * premioX;

            if(numeradorA % determinante != 0 || numeradorB % determinante != 0){
                continue;
            }

            long apretadasA = numeradorA / determinante;
            long apretadasB = numeradorB / determinante;

            if(apretadasA < 0 || apretadasB < 0){
                continue;
            }

            total += apretadasA * 3 + apretadasB;
        }

        return total;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        Pattern numeros = Pattern.compile("\\d+");
        maquinas = new ArrayList<>();

        try {
            List<Long> valores = new ArrayList<>();
            Matcher matcher = numeros.matcher(Files.readString(archivo.toPath()));

            while(matcher.find()){
                valores.add(Long.parseLong(matcher.group()));
            }

            for(int i = 0; i + 5 < valores.size(); i += 6){
                maquinas.add(new long[]{valores.get(i), valores.get(i + 1), valores.get(i + 2), valores.get(i + 3), valores.get(i + 4), valores.get(i + 5)});
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
