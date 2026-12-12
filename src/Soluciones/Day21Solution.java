package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day21Solution {
    private static final String[] TECLADO_NUMERICO = {"789", "456", "123", " 0A"};
    private static final String[] TECLADO_DIRECCIONAL = {" ^A", "<v>"};

    private List<String> codigos;
    private Map<String, Long> memoria;

    public Day21Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        return complejidadTotal(2);
    }

    public long resolverParte2(){
        return complejidadTotal(25);
    }

    private long complejidadTotal(int robots){
        memoria = new HashMap<>();
        long total = 0;

        for(String codigo : codigos){
            long largo = costoSecuencia(codigo, robots, TECLADO_NUMERICO);
            long valor = Long.parseLong(codigo.replaceAll("\\D", ""));

            total += largo * valor;
        }

        return total;
    }

    private long costoSecuencia(String secuencia, int profundidad, String[] teclado){
        long total = 0;
        char anterior = 'A';

        for(char actual : secuencia.toCharArray()){
            total += costoMovimiento(anterior, actual, profundidad, teclado);
            anterior = actual;
        }

        return total;
    }

    private long costoMovimiento(char desde, char hasta, int profundidad, String[] teclado){
        String clave = desde + "" + hasta + profundidad + (teclado == TECLADO_NUMERICO ? "N" : "D");

        if(memoria.containsKey(clave)){
            return memoria.get(clave);
        }

        int[] origen = posicion(teclado, desde);
        int[] destino = posicion(teclado, hasta);
        int[] hueco = posicion(teclado, ' ');
        int df = destino[0] - origen[0];
        int dc = destino[1] - origen[1];

        String vertical = (df > 0 ? "v" : "^").repeat(Math.abs(df));
        String horizontal = (dc > 0 ? ">" : "<").repeat(Math.abs(dc));

        long mejor = Long.MAX_VALUE;

        if(!(origen[0] == hueco[0] && destino[1] == hueco[1])){
            mejor = Math.min(mejor, costoCamino(horizontal + vertical + "A", profundidad));
        }

        if(!(origen[1] == hueco[1] && destino[0] == hueco[0])){
            mejor = Math.min(mejor, costoCamino(vertical + horizontal + "A", profundidad));
        }

        memoria.put(clave, mejor);

        return mejor;
    }

    private long costoCamino(String camino, int profundidad){
        if(profundidad == 0){
            return camino.length();
        }

        return costoSecuencia(camino, profundidad - 1, TECLADO_DIRECCIONAL);
    }

    private int[] posicion(String[] teclado, char tecla){
        for(int i = 0; i < teclado.length; i++){
            int j = teclado[i].indexOf(tecla);

            if(j >= 0){
                return new int[]{i, j};
            }
        }

        return null;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        codigos = new ArrayList<>();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(!linea.isBlank()){
                    codigos.add(linea.trim());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
