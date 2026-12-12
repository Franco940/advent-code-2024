package Soluciones;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Day23Solution {
    private Map<String, Set<String>> conexiones;
    private Set<String> mejorGrupo;

    public Day23Solution(String nombreInput){
        leerInput(nombreInput);
    }

    public int resolverParte1(){
        List<String> computadoras = new ArrayList<>(conexiones.keySet());
        computadoras.sort(String::compareTo);
        int grupos = 0;

        for(int i = 0; i < computadoras.size(); i++){
            String primera = computadoras.get(i);

            for(String segunda : conexiones.get(primera)){
                if(segunda.compareTo(primera) <= 0){
                    continue;
                }

                for(String tercera : conexiones.get(segunda)){
                    if(tercera.compareTo(segunda) <= 0 || !conexiones.get(primera).contains(tercera)){
                        continue;
                    }

                    if(primera.startsWith("t") || segunda.startsWith("t") || tercera.startsWith("t")){
                        grupos++;
                    }
                }
            }
        }

        return grupos;
    }

    public String resolverParte2(){
        mejorGrupo = new HashSet<>();
        bronKerbosch(new HashSet<>(), new HashSet<>(conexiones.keySet()), new HashSet<>());

        return String.join(",", new TreeSet<>(mejorGrupo));
    }

    private void bronKerbosch(Set<String> grupo, Set<String> candidatos, Set<String> excluidos){
        if(candidatos.isEmpty() && excluidos.isEmpty()){
            if(grupo.size() > mejorGrupo.size()){
                mejorGrupo = new HashSet<>(grupo);
            }

            return;
        }

        String pivote = null;

        for(String opcion : candidatos){
            pivote = opcion;
            break;
        }

        if(pivote == null){
            for(String opcion : excluidos){
                pivote = opcion;
                break;
            }
        }

        Set<String> aRecorrer = new HashSet<>(candidatos);
        aRecorrer.removeAll(conexiones.get(pivote));

        for(String computadora : aRecorrer){
            Set<String> vecinos = conexiones.get(computadora);

            Set<String> nuevoGrupo = new HashSet<>(grupo);
            nuevoGrupo.add(computadora);

            Set<String> nuevosCandidatos = new HashSet<>(candidatos);
            nuevosCandidatos.retainAll(vecinos);

            Set<String> nuevosExcluidos = new HashSet<>(excluidos);
            nuevosExcluidos.retainAll(vecinos);

            bronKerbosch(nuevoGrupo, nuevosCandidatos, nuevosExcluidos);

            candidatos.remove(computadora);
            excluidos.add(computadora);
        }
    }

    private void leerInput(String nombreInput){
        File archivo = new File(nombreInput);
        conexiones = new HashMap<>();

        try {
            for(String linea : Files.readAllLines(archivo.toPath())){
                if(linea.isBlank()){
                    continue;
                }

                String[] partes = linea.trim().split("-");

                conexiones.computeIfAbsent(partes[0], clave -> new HashSet<>()).add(partes[1]);
                conexiones.computeIfAbsent(partes[1], clave -> new HashSet<>()).add(partes[0]);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
