package com.grupo8.trabarq002;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

class Computador {
    private String processador;
    private String memoriaRAM;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public Computador(String processador, String memoriaRAM, String armazenamento,
                      String placaDeVideo, String sistemaOperacional) {
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.armazenamento = armazenamento;
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public String toString() {
        return
                "- Processador: " + processador +
                "\n- Memória RAM: " + memoriaRAM +
                "\n- Armazenamento: " + armazenamento +
                "\n- Placa de Vídeo: " + (placaDeVideo != null ? placaDeVideo : "Não possui") +
                "\n- Sistema Operacional: " + (sistemaOperacional != null ? sistemaOperacional : "Não informado");
    }
}

class ComputadorBuilder {
    private String processador;
    private String memoriaRAM;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public ComputadorBuilder setProcessador(String processador) {
        this.processador = processador;
        return this;
    }

    public ComputadorBuilder setMemoriaRAM(String memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
        return this;
    }

    public ComputadorBuilder setArmazenamento(String armazenamento) {
        this.armazenamento = armazenamento;
        return this;
    }

    public ComputadorBuilder setPlacaDeVideo(String placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
        return this;
    }

    public ComputadorBuilder setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
        return this;
    }

    public Computador build() {
        return new Computador(processador, memoriaRAM, armazenamento, placaDeVideo, sistemaOperacional);
    }
}

@SpringBootApplication
public class BuilderApplication {

    public static void main(String[] args) {

        SpringApplication.run(BuilderApplication.class, args);

        Computador computadorBasico = new ComputadorBuilder()
                .setProcessador("Intel Core i5")
                .setMemoriaRAM("8GB")
                .setArmazenamento("256GB SSD")
                .build();

        Computador computadorGamer = new ComputadorBuilder()
                .setProcessador("AMD Ryzen 7 7800X3D")
                .setMemoriaRAM("32GB")
                .setArmazenamento("1TB SSD")
                .setPlacaDeVideo("NVIDIA RTX 5070")
                .build();

        System.out.println("COMPUTADOR BÁSICO:");
        System.out.println(computadorBasico);

        System.out.println();

        System.out.println("COMPUTADOR GAMER:");
        System.out.println(computadorGamer);
    }
}