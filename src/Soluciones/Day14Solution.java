package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day14Solution {
    private final int ANCHO;
    private final int ALTO;
    private List<int[]> robots;

    public Day14Solution(String nombreInput, int ancho, int alto){
        this.ANCHO = ancho;
        this.ALTO = alto;
        leerInput(nombreInput);
    }

    public long resolverParte1(){
        long[] cuadrantes = new long[4];
        int mitadX = ANCHO / 2;
        int mitadY = ALTO / 2;

        for(int[] robot : robots){
            int x = posicion(robot[0], robot[2], 100, ANCHO);
            int y = posicion(robot[1], robot[3], 100, ALTO);

            if(x == mitadX || y == mitadY){
                continue;
            }

            int cuadrante = (x < mitadX ? 0 : 1) + (y < mitadY ? 0 : 2);
            cuadrantes[cuadrante]++;
        }

        return cuadrantes[0] * cuadrantes[1] * cuadrantes[2] * cuadrantes[3];
    }

    public int resolverParte2(){
        for(int segundo = 0; segundo < ANCHO * ALTO; segundo++){
            boolean[][] ocupado = new boolean[ANCHO][ALTO];
            boolean superpuestos = false;

            for(int[] robot : robots){
                int x = posicion(robot[0], robot[2], segundo, ANCHO);
                int y = posicion(robot[1], robot[3], segundo, ALTO);

                if(ocupado[x][y]){
                    superpuestos = true;
                    break;
                }

                ocupado[x][y] = true;
            }

            if(!superpuestos){
                return segundo;
            }
        }

        return -1;
    }

    public String dibujar(int segundo){
        char[][] dibujo = new char[ALTO][ANCHO];

        for(char[] fila : dibujo){
            Arrays.fill(fila, '.');
        }

        for(int[] robot : robots){
            dibujo[posicion(robot[1], robot[3], segundo, ALTO)][posicion(robot[0], robot[2], segundo, ANCHO)] = '#';
        }

        StringBuilder resultado = new StringBuilder();

        for(char[] fila : dibujo){
            resultado.append(fila).append('\n');
        }

        return resultado.toString();
    }

    private int posicion(int inicial, int velocidad, int segundos, int tamanio){
        return (int) Math.floorMod(inicial + (long) velocidad * segundos, tamanio);
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        Pattern numeros = Pattern.compile("-?\\d+");
        robots = new ArrayList<>();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(linea.isBlank()){
                    continue;
                }

                Matcher matcher = numeros.matcher(linea);
                int[] robot = new int[4];

                for(int i = 0; i < 4 && matcher.find(); i++){
                    robot[i] = Integer.parseInt(matcher.group());
                }

                robots.add(robot);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
