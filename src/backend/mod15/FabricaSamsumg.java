package backend.mod15;

public class FabricaSamsumg implements FabricaDeEletronicos{
    @Override
    public FoneDeOuvido criarFone() {
        return new GalaxyBuds();
    }

    @Override
    public RelogioInteligente criarRelogio() {
        return new GalaxyWatch();
    }
}
