/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Anna
 */
public class Veiculo {
   
    private String motor;
    private String transmissao;
    private String cor;
    private int rodas;

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public void setTransmissao(String transmissao) {
        this.transmissao = transmissao;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setRodas(int rodas) {
        this.rodas = rodas;
    }

    public void mostrarDetalhes() {
        System.out.println("Motor: " + motor);
        System.out.println("Transmissao: " + transmissao);
        System.out.println("Cor: " + cor);
        System.out.println("Rodas: " + rodas);
        System.out.println("--------------------------");
    }
}