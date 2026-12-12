package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class Day18Solution {
    private final int TAMANIO;
    private final int CANTIDAD_BYTES;
    private List<int[]> bytes;
    private final int[][] movimientos = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public Day18Solution(String nombreInput, int tamanio, int cantidadBytes){
        this.TAMANIO = tamanio;
        this.CANTIDAD_BYTES = cantidadBytes;
        leerInput(nombreInput);
    }

    public int resolverParte1(){
        return pasosMinimos(CANTIDAD_BYTES);
    }

    public String resolverParte2(){
        int bajo = 0;
        int alto = bytes.size();

        while(bajo < alto){
            int medio = (bajo + alto) / 2;

            if(pasosMinimos(medio + 1) < 0){
                alto = medio;
            }else{
                bajo = medio + 1;
            }
        }

        return bytes.get(bajo)[0] + "," + bytes.get(bajo)[1];
    }

    private int pasosMinimos(int caidos){
        boolean[][] corrupto = new boolean[TAMANIO][TAMANIO];

        for(int i = 0; i < caidos && i < bytes.size(); i++){
            corrupto[bytes.get(i)[0]][bytes.get(i)[1]] = true;
        }

        int[][] distancia = new int[TAMANIO][TAMANIO];

        for(int[] fila : distancia){
            Arrays.fill(fila, -1);
        }

        Deque<int[]> cola = new ArrayDeque<>();
        distancia[0][0] = 0;
        cola.add(new int[]{0, 0});

        while(!cola.isEmpty()){
            int[] actual = cola.poll();

            if(actual[0] == TAMANIO - 1 && actual[1] == TAMANIO - 1){
                return distancia[actual[0]][actual[1]];
            }

            for(int[] movimiento : movimientos){
                int x = actual[0] + movimiento[0];
                int y = actual[1] + movimiento[1];

                if(x < 0 || y < 0 || x >= TAMANIO || y >= TAMANIO || corrupto[x][y] || distancia[x][y] >= 0){
                    continue;
                }

                distancia[x][y] = distancia[actual[0]][actual[1]] + 1;
                cola.add(new int[]{x, y});
            }
        }

        return -1;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        bytes = new ArrayList<>();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(linea.isBlank()){
                    continue;
                }

                String[] partes = linea.split(",");
                bytes.add(new int[]{Integer.parseInt(partes[0].trim()), Integer.parseInt(partes[1].trim())});
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
