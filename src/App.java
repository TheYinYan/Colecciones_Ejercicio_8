import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Carta> listaCartas = new ArrayList<>();
        Carta carta = new Carta();
        Carta cartaAnterior = carta;
        for (int i = 0; i < 10; i++) {
            cartaAnterior = carta;
            carta = new Carta();
            while (carta.getNum().equals(cartaAnterior.getNum()) && carta.getPalo().equals(cartaAnterior.getPalo())) {
                carta = new Carta();
            }
            listaCartas.add(carta);
        }

        for (Carta carta2 : listaCartas) {
            System.out.println(carta2);
        }
    }
}
