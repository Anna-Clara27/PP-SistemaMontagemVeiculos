/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builderV;

/**
 *
 * @author Anna
 */
public class MotoBuilder extends VeiculoBuilder{
    
    @Override
    public void construirMotor() {
        veiculo.setMotor("150cc");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual");
    }

    @Override
    public void construirCor() {
        veiculo.setCor("Vermelha");
    }

    @Override
    public void construirRodas() {
        veiculo.setRodas(2);
    }
}