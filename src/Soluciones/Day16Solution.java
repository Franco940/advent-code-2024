package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Day16Solution {
    private static final int ESTE = 1;
    private static final long INFINITO = Long.MAX_VALUE / 4;

    private List<String> mapa;
    private final int[][] movimientos = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    private int[] inicio;
    private int[] fin;

    public Day16Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        long[][][] desdeInicio = dijkstra(false);

        return mejorPuntaje(desdeInicio);
    }

    public int resolverParte2(){
        long[][][] desdeInicio = dijkstra(false);
        long[][][] hastaFin = dijkstra(true);
        long mejor = mejorPuntaje(desdeInicio);
        int baldosas = 0;

        for(int i = 0; i < mapa.size(); i++){
            for(int j = 0; j < mapa.get(i).length(); j++){
                for(int d = 0; d < 4; d++){
                    if(desdeInicio[i][j][d] + hastaFin[i][j][d] == mejor){
                        baldosas++;
                        break;
                    }
                }
            }
        }

        return baldosas;
    }

    private long mejorPuntaje(long[][][] desdeInicio){
        long mejor = INFINITO;

        for(int d = 0; d < 4; d++){
            mejor = Math.min(mejor, desdeInicio[fin[0]][fin[1]][d]);
        }

        return mejor;
    }

    private long[][][] dijkstra(boolean invertido){
        int filas = mapa.size();
        int columnas = mapa.get(0).length();
        long[][][] distancias = new long[filas][columnas][4];

        for(long[][] fila : distancias){
            for(long[] celda : fila){
                Arrays.fill(celda, INFINITO);
            }
        }

        PriorityQueue<long[]> cola = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

        if(invertido){
            for(int d = 0; d < 4; d++){
                distancias[fin[0]][fin[1]][d] = 0;
                cola.add(new long[]{0, fin[0], fin[1], d});
            }
        }else{
            distancias[inicio[0]][inicio[1]][ESTE] = 0;
            cola.add(new long[]{0, inicio[0], inicio[1], ESTE});
        }

        while(!cola.isEmpty()){
            long[] actual = cola.poll();
            long costo = actual[0];
            int x = (int) actual[1];
            int y = (int) actual[2];
            int d = (int) actual[3];

            if(costo > distancias[x][y][d]){
                continue;
            }

            int signo = invertido ? -1 : 1;
            int xSiguiente = x + signo * movimientos[d][0];
            int ySiguiente = y + signo * movimientos[d][1];

            if(mapa.get(xSiguiente).charAt(ySiguiente) != '#'){
                relajar(cola, distancias, xSiguiente, ySiguiente, d, costo + 1);
            }

            relajar(cola, distancias, x, y, (d + 1) % 4, costo + 1000);
            relajar(cola, distancias, x, y, (d + 3) % 4, costo + 1000);
        }

        return distancias;
    }

    private void relajar(PriorityQueue<long[]> cola, long[][][] distancias, int x, int y, int d, long costo){
        if(costo < distancias[x][y][d]){
            distancias[x][y][d] = costo;
            cola.add(new long[]{costo, x, y, d});
        }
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

        for(int i = 0; i < mapa.size(); i++){
            if(mapa.get(i).indexOf('S') >= 0){
                inicio = new int[]{i, mapa.get(i).indexOf('S')};
            }

            if(mapa.get(i).indexOf('E') >= 0){
                fin = new int[]{i, mapa.get(i).indexOf('E')};
            }
        }
    }
}
