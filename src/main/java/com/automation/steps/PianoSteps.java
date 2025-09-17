package com.automation.steps;

import com.automation.pages.PianoPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.HashMap;

public class PianoSteps {

    private final PianoPage pianoPage;

    //Mapeo de teclas a notas musicales
    private static final Map<String, String> TECLAS_A_NOTAS = new HashMap<>() {{
        put("R", "si");
        put("Z", "do");
        put("X", "re");
        put("E", "la");
        put("W", "sol");
        put("Q", "fa");
    }};

    public PianoSteps() {
        this.pianoPage = new PianoPage();
    }

    @Step("Abrir la página del piano")
    public void abrirPiano() {
        pianoPage.abrirPiano();
    }


     //Step principal que recibe el array de teclas y genera la secuencia legible
    public void tocarSecuencia(String[] secuencia) {
        // Convertimos a notas musicales legibles
        String secuenciaNotas = Arrays.stream(secuencia)
                .map(tecla -> TECLAS_A_NOTAS.getOrDefault(tecla, tecla))
                .collect(Collectors.joining(", "));

        System.out.println("Tocando: " + secuenciaNotas);

        //Llamamos al Step que Serenity va a mostrar en el reporte
        tocarSecuenciaLegible(secuenciaNotas);

        //Registramos la secuencia en la sección de reportes
        Serenity.recordReportData()
                .withTitle("Secuencia de notas")
                .andContents(secuenciaNotas);
    }


    //Step que Serenity mostrará en el reporte
    //Recibe la secuencia legible en notas y toca las teclas correspondientes
    @Step("Tocar la secuencia de notas: {0}")
    public void tocarSecuenciaLegible(String secuenciaLegible) {
        // Convertimos las notas legibles a teclas
        String[] teclas = Arrays.stream(secuenciaLegible.split(", "))
                .map(this::notaAMetodoTecla)
                .toArray(String[]::new);

        //Ejecutamos la secuencia en el piano
        pianoPage.tocarTeclas(teclas);
    }


     //Metodo auxiliar para convertir nota de reporte a tecla para el piano
    private String notaAMetodoTecla(String nota) {
        return TECLAS_A_NOTAS.entrySet().stream()
                .filter(entry -> entry.getValue().equals(nota))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(nota);
    }
}
