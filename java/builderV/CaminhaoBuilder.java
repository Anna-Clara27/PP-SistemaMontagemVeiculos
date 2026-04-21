/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builderV;

/**
 *
 * @author Anna
 */
public class CaminhaoBuilder extends VeiculoBuilder{
   
     @Override
     public void construirMotor() {
        veiculo.setMotor("Diesel 6 cilindros");
    }

     @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual Pesada");
    }

     @Override
    public void construirCor() {
        veiculo.setCor("Branco");
    }

     @Override
    public void construirRodas() {
        veiculo.setRodas(8);
    }
}