import Soluciones.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n##### - Advent of Code 2024 - #####");

        Day1Solution diaUno = new Day1Solution("inputs/dia1.txt");
        System.out.println("--> SOLUCION DIA 1 PARTE 1: " + diaUno.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 1 PARTE 2: " + diaUno.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day2Solution diaDos = new Day2Solution("inputs/dia2.txt");
        System.out.println("--> SOLUCION DIA 2 PARTE 1: " + diaDos.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 2 PARTE 2: " + diaDos.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day3Solution diaTres = new Day3Solution("inputs/dia3.txt");
        System.out.println("--> SOLUCION DIA 3 PARTE 1: " + diaTres.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 3 PARTE 2: " + diaTres.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day4Solution diaCuatro = new Day4Solution("inputs/dia4.txt");
        System.out.println("--> SOLUCION DIA 4 PARTE 1: " + diaCuatro.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 4 PARTE 2: " + diaCuatro.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day5Solution diaCinco = new Day5Solution("inputs/dia5.txt");
        System.out.println("--> SOLUCION DIA 5 PARTE 1: " + diaCinco.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 5 PARTE 2: " + diaCinco.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day6Solution diaSeis = new Day6Solution("inputs/dia6.txt", 130);
        System.out.println("--> SOLUCION DIA 6 PARTE 1: " + diaSeis.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 6 PARTE 2: " + diaSeis.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day7Solution diaSiete = new Day7Solution("inputs/dia7.txt");
        System.out.println("--> SOLUCION DIA 7 PARTE 1: " + diaSiete.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 7 PARTE 2: " + diaSiete.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day8Solution diaOcho = new Day8Solution("inputs/dia8.txt", 50);
        System.out.println("--> SOLUCION DIA 8 PARTE 1: " + diaOcho.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 8 PARTE 2: " + diaOcho.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day9Solution diaNueve = new Day9Solution("inputs/dia9.txt");
        System.out.println("--> SOLUCION DIA 9 PARTE 1: " + diaNueve.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 9 PARTE 2: " + diaNueve.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day10Solution diaDiez = new Day10Solution("inputs/dia10.txt", 60);
        System.out.println("--> SOLUCION DIA 10 PARTE 1: " + diaDiez.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 10 PARTE 2: " + diaDiez.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day11Solution diaOnce = new Day11Solution("inputs/dia11.txt");
        System.out.println("--> SOLUCION DIA 11 PARTE 1: " + diaOnce.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 11 PARTE 2: " + diaOnce.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day12Solution diaDoce = new Day12Solution("inputs/dia12.txt");
        System.out.println("--> SOLUCION DIA 12 PARTE 1: " + diaDoce.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 12 PARTE 2: " + diaDoce.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day13Solution diaTrece = new Day13Solution("inputs/dia13.txt");
        System.out.println("--> SOLUCION DIA 13 PARTE 1: " + diaTrece.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 13 PARTE 2: " + diaTrece.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day14Solution diaCatorce = new Day14Solution("inputs/dia14.txt", 101, 103);
        System.out.println("--> SOLUCION DIA 14 PARTE 1: " + diaCatorce.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 14 PARTE 2: " + diaCatorce.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day15Solution diaQuince = new Day15Solution("inputs/dia15.txt");
        System.out.println("--> SOLUCION DIA 15 PARTE 1: " + diaQuince.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 15 PARTE 2: " + diaQuince.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day16Solution diaDieciseis = new Day16Solution("inputs/dia16.txt");
        System.out.println("--> SOLUCION DIA 16 PARTE 1: " + diaDieciseis.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 16 PARTE 2: " + diaDieciseis.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day17Solution diaDiecisiete = new Day17Solution("inputs/dia17.txt");
        System.out.println("--> SOLUCION DIA 17 PARTE 1: " + diaDiecisiete.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 17 PARTE 2: " + diaDiecisiete.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day18Solution diaDieciocho = new Day18Solution("inputs/dia18.txt", 71, 1024);
        System.out.println("--> SOLUCION DIA 18 PARTE 1: " + diaDieciocho.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 18 PARTE 2: " + diaDieciocho.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day19Solution diaDiecinueve = new Day19Solution("inputs/dia19.txt");
        System.out.println("--> SOLUCION DIA 19 PARTE 1: " + diaDiecinueve.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 19 PARTE 2: " + diaDiecinueve.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day20Solution diaVeinte = new Day20Solution("inputs/dia20.txt", 100);
        System.out.println("--> SOLUCION DIA 20 PARTE 1: " + diaVeinte.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 20 PARTE 2: " + diaVeinte.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day21Solution diaVeintiuno = new Day21Solution("inputs/dia21.txt");
        System.out.println("--> SOLUCION DIA 21 PARTE 1: " + diaVeintiuno.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 21 PARTE 2: " + diaVeintiuno.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day22Solution diaVeintidos = new Day22Solution("inputs/dia22.txt");
        System.out.println("--> SOLUCION DIA 22 PARTE 1: " + diaVeintidos.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 22 PARTE 2: " + diaVeintidos.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day23Solution diaVeintitres = new Day23Solution("inputs/dia23.txt");
        System.out.println("--> SOLUCION DIA 23 PARTE 1: " + diaVeintitres.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 23 PARTE 2: " + diaVeintitres.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day24Solution diaVeinticuatro = new Day24Solution("inputs/dia24.txt");
        System.out.println("--> SOLUCION DIA 24 PARTE 1: " + diaVeinticuatro.resolverParte1() + " <-- OK");
        System.out.println("--> SOLUCION DIA 24 PARTE 2: " + diaVeinticuatro.resolverParte2() + " <-- OK");

        System.out.println("===============================================================");

        Day25Solution diaVeinticinco = new Day25Solution("inputs/dia25.txt");
        System.out.println("--> SOLUCION DIA 25 PARTE 1: " + diaVeinticinco.resolverParte1() + " <-- OK");

        System.out.println("===============================================================");
    }
}
