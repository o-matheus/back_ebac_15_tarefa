package backend.mod15;

public class GalaxyWatch implements RelogioInteligente {

    @Override
    public void realizarPagamento() {
        System.out.println("Efetuando transação via Samsung Pay com tecnologia NFC e proteção pela plataforma de segurança Samsung Knox.");
    }

    @Override
    public void lerBatimentos() {
        // O diferencial da Samsung é o sensor BioActive que faz 3 coisas ao mesmo tempo
        System.out.println("Utilizando o sensor BioActive 3-em-1 para monitorar batimentos ópticos, sinais elétricos cardíacos e impedância bioelétrica.");
    }

    @Override
    public void registrarExercicio() {
        System.out.println("Rastreamento automático de atividades físicas e análise de composição corporal (BIA) para medir gordura e massa muscular esquelética.");
    }
}
