package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Day12Solution {
    private List<String> mapa;
    private final int[][] movimientos = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public Day12Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        long total = 0;

        for(List<int[]> region : buscarRegiones()){
            total += (long) region.size() * perimetro(region);
        }

        return total;
    }

    public long resolverParte2(){
        long total = 0;

        for(List<int[]> region : buscarRegiones()){
            total += (long) region.size() * lados(region);
        }

        return total;
    }

    private List<List<int[]>> buscarRegiones(){
        int filas = mapa.size();
        int columnas = mapa.get(0).length();
        boolean[][] visitado = new boolean[filas][columnas];
        List<List<int[]>> regiones = new ArrayList<>();

        for(int i = 0; i < filas; i++){
            for(int j = 0; j < columnas; j++){
                if(visitado[i][j]){
                    continue;
                }

                List<int[]> region = new ArrayList<>();
                Deque<int[]> pila = new ArrayDeque<>();
                pila.push(new int[]{i, j});
                visitado[i][j] = true;

                while(!pila.isEmpty()){
                    int[] actual = pila.pop();
                    region.add(actual);

                    for(int[] movimiento : movimientos){
                        int x = actual[0] + movimiento[0];
                        int y = actual[1] + movimiento[1];

                        if(mismaPlanta(actual[0], actual[1], x, y) && !visitado[x][y]){
                            visitado[x][y] = true;
                            pila.push(new int[]{x, y});
                        }
                    }
                }

                regiones.add(region);
            }
        }

        return regiones;
    }

    private int perimetro(List<int[]> region){
        int perimetro = 0;

        for(int[] parcela : region){
            for(int[] movimiento : movimientos){
                if(!mismaPlanta(parcela[0], parcela[1], parcela[0] + movimiento[0], parcela[1] + movimiento[1])){
                    perimetro++;
                }
            }
        }

        return perimetro;
    }

    private int lados(List<int[]> region){
        int esquinas = 0;

        for(int[] parcela : region){
            int x = parcela[0];
            int y = parcela[1];

            for(int d = 0; d < 4; d++){
                int[] primero = movimientos[d];
                int[] segundo = movimientos[(d + 1) % 4];

                boolean primeroIgual = mismaPlanta(x, y, x + primero[0], y + primero[1]);
                boolean segundoIgual = mismaPlanta(x, y, x + segundo[0], y + segundo[1]);
                boolean diagonalIgual = mismaPlanta(x, y, x + primero[0] + segundo[0], y + primero[1] + segundo[1]);

                if(!primeroIgual && !segundoIgual){
                    esquinas++;
                }

                if(primeroIgual && segundoIgual && !diagonalIgual){
                    esquinas++;
                }
            }
        }

        return esquinas;
    }

    private boolean mismaPlanta(int x1, int y1, int x2, int y2){
        if(x2 < 0 || y2 < 0 || x2 >= mapa.size() || y2 >= mapa.get(0).length()){
            return false;
        }

        return mapa.get(x1).charAt(y1) == mapa.get(x2).charAt(y2);
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);

        try {
            mapa = Files.readAllLines(archivo.toPath()).stream()
                    .filter(linea -> !linea.isBlank())
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
