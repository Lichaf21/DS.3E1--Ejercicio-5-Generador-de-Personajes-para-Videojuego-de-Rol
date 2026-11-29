public class Main {
    public static void main(String[] args) {
        FabricaPersonaje guerrero = new FabricaGuerrero();
        FabricaPersonaje mago = new FabricaMago();
        FabricaPersonaje arquero = new FabricaArquero();
        System.out.println(guerrero.crear());
        System.out.println(mago.crear());
        System.out.println(arquero.crear());
    }
}
