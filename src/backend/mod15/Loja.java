package backend.mod15;

import java.util.Scanner;

public class Loja {
    static void main() {
        int op = 0;

        Scanner s = new Scanner(System.in);
        System.out.println("Bem vindo a loja, selecione a opção do kit que você quer retirar(Smartwatch + fone de ouvido): \n1 - Apple\n2 - Samsumg");
        op = s.nextInt();

        switch (op) {
            case 1 :
                System.out.println("Você está levando um Apple Watch e um Air Pods!");
                FabricaDeEletronicos fabricaA = new FabricaApple();
                testarAparelhos(fabricaA);
                break;
            case 2:
                System.out.println("Você está levando um Galaxy Watch e um Galaxy Buds!");
                FabricaDeEletronicos fabricaS = new FabricaSamsumg();
                testarAparelhos(fabricaS);
                break;
            default:
                System.out.println("Opção inválida.");
                break;
        }
    }

    private static void testarAparelhos(FabricaDeEletronicos fabrica) {
        RelogioInteligente relogio = fabrica.criarRelogio();
        FoneDeOuvido fone = fabrica.criarFone();

        relogio.lerBatimentos();
        fone.tocarMusica();
    }


}
