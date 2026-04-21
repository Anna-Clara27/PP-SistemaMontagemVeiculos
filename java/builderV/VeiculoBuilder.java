/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builderV;

/**
 *
 * @author Anna
 */
import model.Veiculo;

public abstract class VeiculoBuilder {
    
    protected Veiculo veiculo;

    public void criarVeiculo() {
        veiculo = new Veiculo();
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public abstract void construirMotor();
    public abstract void construirTransmissao();
    public abstract void construirCor();
    public abstract void construirRodas();
}