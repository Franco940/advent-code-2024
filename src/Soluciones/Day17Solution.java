package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day17Solution {
    private long registroA;
    private long registroB;
    private long registroC;
    private int[] programa;

    public Day17Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public String resolverParte1(){
        StringJoiner salida = new StringJoiner(",");

        for(int valor : ejecutar(registroA)){
            salida.add(String.valueOf(valor));
        }

        return salida.toString();
    }

    public long resolverParte2(){
        return buscarA(0, programa.length - 1);
    }

    private long buscarA(long prefijo, int posicion){
        if(posicion < 0){
            return prefijo;
        }

        for(int digito = 0; digito < 8; digito++){
            long candidato = prefijo * 8 + digito;

            if(candidato == 0){
                continue;
            }

            List<Integer> salida = ejecutar(candidato);
            int[] esperado = Arrays.copyOfRange(programa, posicion, programa.length);

            if(coincide(salida, esperado)){
                long resultado = buscarA(candidato, posicion - 1);

                if(resultado >= 0){
                    return resultado;
                }
            }
        }

        return -1;
    }

    private boolean coincide(List<Integer> salida, int[] esperado){
        if(salida.size() != esperado.length){
            return false;
        }

        for(int i = 0; i < esperado.length; i++){
            if(salida.get(i) != esperado[i]){
                return false;
            }
        }

        return true;
    }

    private List<Integer> ejecutar(long a){
        long b = registroB;
        long c = registroC;
        int puntero = 0;
        List<Integer> salida = new ArrayList<>();

        while(puntero < programa.length - 1){
            int instruccion = programa[puntero];
            int operando = programa[puntero + 1];
            long combo = switch(operando){
                case 4 -> a;
                case 5 -> b;
                case 6 -> c;
                default -> operando;
            };

            switch(instruccion){
                case 0 -> a = a >> combo;
                case 1 -> b = b ^ operando;
                case 2 -> b = combo & 7;
                case 3 -> {
                    if(a != 0){
                        puntero = operando;
                        continue;
                    }
                }
                case 4 -> b = b ^ c;
                case 5 -> salida.add((int) (combo & 7));
                case 6 -> b = a >> combo;
                case 7 -> c = a >> combo;
            }

            puntero += 2;
        }

        return salida;
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);

        try {
            String contenido = Files.readString(archivo.toPath());
            Matcher matcher = Pattern.compile("Register A: (\\d+)\\s+Register B: (\\d+)\\s+Register C: (\\d+)\\s+Program: ([\\d,]+)").matcher(contenido);

            if(matcher.find()){
                registroA = Long.parseLong(matcher.group(1));
                registroB = Long.parseLong(matcher.group(2));
                registroC = Long.parseLong(matcher.group(3));
                programa = Arrays.stream(matcher.group(4).split(",")).mapToInt(Integer::parseInt).toArray();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
