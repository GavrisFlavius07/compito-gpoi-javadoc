package compito.gavris;

public class Main {
    public static void main(String[] args) {
        ContoBancario conto = new ContoBancario("IT12X0542811101000000123", 1000.0);
        System.out.println(conto.toString());
        conto.deposita(500.0);
        System.out.println(conto.toString());
    }
}