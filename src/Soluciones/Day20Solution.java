package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class Day20Solution {
    private final int AHORRO_MINIMO;
    private List<String> mapa;
    private final int[][] movimientos = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public Day20Solution(String nombreInput, int ahorroMinimo){
        this.AHORRO_MINIMO = ahorroMinimo;
        leerInput(nombreInput);
    }

    public int resolverParte1(){
        return contarTrampas(2);
    }

    public int resolverParte2(){
        return contarTrampas(20);
    }

    private int contarTrampas(int duracionMaxima){
        int[][] distancia = distanciasDesdeInicio();
        List<int[]> pista = new ArrayList<>();

        for(int i = 0; i < distancia.length; i++){
            for(int j = 0; j < distancia[i].length; j++){
                if(distancia[i][j] >= 0){
                    pista.add(new int[]{i, j});
                }
            }
        }

        int trampas = 0;

        for(int[] desde : pista){
            for(int[] hasta : pista){
                int salto = Math.abs(desde[0] - hasta[0]) + Math.abs(desde[1] - hasta[1]);

                if(salto > duracionMaxima){
                    continue;
                }

                int ahorro = distancia[hasta[0]][hasta[1]] - distancia[desde[0]][desde[1]] - salto;

                if(ahorro >= AHORRO_MINIMO){
                    trampas++;
                }
            }
        }

        return trampas;
    }

    private int[][] distanciasDesdeInicio(){
        int[][] distancia = new int[mapa.size()][mapa.get(0).length()];

        for(int[] fila : distancia){
            Arrays.fill(fila, -1);
        }

        Deque<int[]> cola = new ArrayDeque<>();

        for(int i = 0; i < mapa.size(); i++){
            int columna = mapa.get(i).indexOf('S');

            if(columna >= 0){
                distancia[i][columna] = 0;
                cola.add(new int[]{i, columna});
            }
        }

        while(!cola.isEmpty()){
            int[] actual = cola.poll();

            for(int[] movimiento : movimientos){
                int x = actual[0] + movimiento[0];
                int y = actual[1] + movimiento[1];

                if(x < 0 || y < 0 || x >= mapa.size() || y >= mapa.get(0).length()){
                    continue;
                }

                if(mapa.get(x).charAt(y) == '#' || distancia[x][y] >= 0){
                    continue;
                }

                distancia[x][y] = distancia[actual[0]][actual[1]] + 1;
                cola.add(new int[]{x, y});
            }
        }

        return distancia;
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
