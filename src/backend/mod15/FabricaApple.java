package backend.mod15;

public class FabricaApple implements FabricaDeEletronicos{

    @Override
    public FoneDeOuvido criarFone() {
        return new AirPods();
    }

    @Override
    public RelogioInteligente criarRelogio() {
        return new AppleWatch();
    }
}
