package backend.mod15;

public class AppleWatch implements RelogioInteligente {

    @Override
    public void realizarPagamento() {
        System.out.println("Processando pagamento seguro via Apple Pay utilizando o chip NFC e autenticação biométrica de pulso, sem necessidade de cartão físico.");
    }

    @Override
    public void lerBatimentos() {
        System.out.println("Monitorando frequência cardíaca com sensor óptico de terceira geração e realizando eletrocardiograma (ECG) para detecção de fibrilação atrial.");
    }

    @Override
    public void registrarExercicio() {
        System.out.println("Rastreando métricas avançadas com GPS de dupla frequência e fechando os anéis de atividade através de algoritmos de movimento calibrados.");
    }
}
