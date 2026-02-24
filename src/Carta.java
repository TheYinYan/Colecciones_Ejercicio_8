public class Carta {
    private String[] paloArray = { "bastos", "copas", "espadas", "oros" };
    private String[] numArray = { "as", "2", "3", "4", "5", "6", "7", "sota", "caballo", "rey" };

    private String palo;
    private String num;

    public Carta() {
        palo = paloArray[(int) (Math.random() * 4)];
        num = numArray[(int) (Math.random() * 10)];
    }

    public String getPalo() {
        return palo;
    }

    public String getNum() {
        return num;
    }

    @Override
    public String toString() {
        return String.format("%s de %s", num, palo);
    }
}
