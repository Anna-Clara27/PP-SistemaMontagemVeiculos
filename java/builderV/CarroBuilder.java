/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builderV;

/**
 *
 * @author Anna
 */
public class CarroBuilder extends VeiculoBuilder {
    
    @Override
    public void construirMotor() {
        veiculo.setMotor("1.6 Flex");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual");
    }

    @Override
    public void construirCor() {
        veiculo.setCor("Branco");
    }

    @Override
    public void construirRodas() {
        veiculo.setRodas(4);
    }
}