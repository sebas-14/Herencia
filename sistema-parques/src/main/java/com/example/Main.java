package com.example;

public class Main {
    public static void main(String[] args) {
        EspacioCultural museoAntioquia = new MuseoAntioquia();
        EspacioCultural parqueExplora = new ParqueExplora();
        EspacioCultural jardinBotanico = new JardinBotanico();

        System.out.println("Museo Antioquia:");
        museoAntioquia.mostrarHorario();
        System.out.println("Requisito de entrada: " + museoAntioquia.obtenerRequisitoEntrada());
        museoAntioquia.realizarActividadPrincipal();

        System.out.println("\nParque Explora:");
        parqueExplora.mostrarHorario();
        System.out.println("Requisito de entrada: " + parqueExplora.obtenerRequisitoEntrada());
        parqueExplora.realizarActividadPrincipal();

        System.out.println("\nJardín Botánico:");
        jardinBotanico.mostrarHorario();
        System.out.println("Requisito de entrada: " + jardinBotanico.obtenerRequisitoEntrada());
        jardinBotanico.realizarActividadPrincipal();
    }
}