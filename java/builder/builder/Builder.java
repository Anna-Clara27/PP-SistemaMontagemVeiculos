/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package builder.builder;

/**
 *
 * @author Anna
 */
import java.util.Scanner;
import builderV.*;
import director.Diretor;
import model.Veiculo;

public class Builder {

    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        Diretor diretor = new Diretor();
        VeiculoBuilder builder = null;

        System.out.println("=== SISTEMA DE MONTAGEM DE VEICULOS ===");
        System.out.println("1 - Carro");
        System.out.println("2 - Caminhao");
        System.out.println("3 - Moto");
        System.out.print("Escolha: ");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                builder = new CarroBuilder();
                break;
            case 2:
                builder = new CaminhaoBuilder();
                break;
            case 3:
                builder = new MotoBuilder();
                break;
            default:
                System.out.println("Opcao invalida!");
                System.exit(0);
        }

        diretor.construir(builder);
        Veiculo veiculo = builder.getVeiculo();

        System.out.println("\nVeiculo montado:");
        veiculo.mostrarDetalhes();

        sc.close();
    }
}