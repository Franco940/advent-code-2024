package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day15Solution {
    private List<String> mapaOriginal;
    private String movimientos;

    public Day15Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        List<String> mapa = new ArrayList<>(mapaOriginal);

        return simular(mapa);
    }

    public long resolverParte2(){
        List<String> mapa = new ArrayList<>();

        for(String fila : mapaOriginal){
            StringBuilder ancha = new StringBuilder();

            for(char celda : fila.toCharArray()){
                switch(celda){
                    case '#' -> ancha.append("##");
                    case 'O' -> ancha.append("[]");
                    case '@' -> ancha.append("@.");
                    default -> ancha.append("..");
                }
            }

            mapa.add(ancha.toString());
        }

        return simular(mapa);
    }

    private long simular(List<String> filas){
        char[][] mapa = new char[filas.size()][];
        int filaRobot = 0;
        int columnaRobot = 0;

        for(int i = 0; i < filas.size(); i++){
            mapa[i] = filas.get(i).toCharArray();

            int posicion = filas.get(i).indexOf('@');

            if(posicion >= 0){
                filaRobot = i;
                columnaRobot = posicion;
            }
        }

        for(char movimiento : movimientos.toCharArray()){
            int df = movimiento == '^' ? -1 : movimiento == 'v' ? 1 : 0;
            int dc = movimiento == '<' ? -1 : movimiento == '>' ? 1 : 0;

            if(df == 0 && dc == 0){
                continue;
            }

            List<int[]> aMover = new ArrayList<>();
            Set<String> agregadas = new HashSet<>();
            aMover.add(new int[]{filaRobot, columnaRobot});
            agregadas.add(filaRobot + "," + columnaRobot);
            boolean bloqueado = false;

            for(int i = 0; i < aMover.size() && !bloqueado; i++){
                int f = aMover.get(i)[0] + df;
                int c = aMover.get(i)[1] + dc;
                char siguiente = mapa[f][c];

                if(siguiente == '#'){
                    bloqueado = true;
                }else if(siguiente == 'O'){
                    agregar(aMover, agregadas, f, c);
                }else if(siguiente == '['){
                    agregar(aMover, agregadas, f, c);
                    agregar(aMover, agregadas, f, c + 1);
                }else if(siguiente == ']'){
                    agregar(aMover, agregadas, f, c);
                    agregar(aMover, agregadas, f, c - 1);
                }
            }

            if(bloqueado){
                continue;
            }

            char[] contenidos = new char[aMover.size()];

            for(int i = 0; i < aMover.size(); i++){
                contenidos[i] = mapa[aMover.get(i)[0]][aMover.get(i)[1]];
                mapa[aMover.get(i)[0]][aMover.get(i)[1]] = '.';
            }

            for(int i = 0; i < aMover.size(); i++){
                mapa[aMover.get(i)[0] + df][aMover.get(i)[1] + dc] = contenidos[i];
            }

            filaRobot += df;
            columnaRobot += dc;
        }

        long total = 0;

        for(int i = 0; i < mapa.length; i++){
            for(int j = 0; j < mapa[i].length; j++){
                if(mapa[i][j] == 'O' || mapa[i][j] == '['){
                    total += 100L * i + j;
                }
            }
        }

        return total;
    }

    private void agregar(List<int[]> aMover, Set<String> agregadas, int fila, int columna){
        if(agregadas.add(fila + "," + columna)){
            aMover.add(new int[]{fila, columna});
        }
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        mapaOriginal = new ArrayList<>();
        StringBuilder secuencia = new StringBuilder();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(linea.startsWith("#")){
                    mapaOriginal.add(linea);
                }else{
                    secuencia.append(linea.trim());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        movimientos = secuencia.toString();
    }
}
