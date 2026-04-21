/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package director;

/**
 *
 * @author Anna
 */
import builderV.VeiculoBuilder;

public class Diretor {
   
    public void construir(VeiculoBuilder builder) {
        builder.criarVeiculo();
        builder.construirMotor();
        builder.construirTransmissao();
        builder.construirCor();
        builder.construirRodas();
    }
}