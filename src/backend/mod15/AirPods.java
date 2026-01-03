package backend.mod15;

public class AirPods implements FoneDeOuvido{
    @Override
    public void tocarMusica() {
        System.out.println("Reproduzindo as músicas com o Spatial Audio, tecnologia de áudio espacial para garantir uma experiência imersiva e tridimensional. ");
    }

    @Override
    public void atenderLigacoes() {
        System.out.println("Microfones com filtragem espacial para retirar o ruido de fundo e utilização dos chips proprietários da linha H para processamento do áudio.");
    }
}
