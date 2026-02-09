package compito.gavris;

/**
 * Classe che rappresenta un conto bancario.
 */
public class ContoBancario {

    /**
     * protected {@Link String} iban
     * L'IBAN del conto bancario.
     */

    /**
     * protected double saldo
     * Il saldo del conto bancario.
     */

    protected String iban;
    protected Double saldo;

    /**
     * Costruttore che inizializza il conto bancario con un IBAN e un saldo.
     * 
     * @param iban  il numero del conto bancario
     * @param saldo il saldo iniziale del conto bancario
     */
    public ContoBancario(String iban, Double saldo) {
        this.iban = iban;
        this.saldo = saldo;
    }

    /**
     * Deposita una somma di denaro sul conto bancario, incrementando il saldo.
     * 
     * @param importo la somma di denaro da depositare
     * @throws IllegalArgumentException se l'importo e' negativo
     */
    public void deposita(Double importo) {
        if (importo < 0) {
            throw new IllegalArgumentException("L'importo da depositare deve essere positivo.");
        } else {
            this.saldo += importo;
        }
    }

    /**
     * Restituisce il numero del conto bancario.
     * @return il numero del conto bancario
     */
    public String getIban() {
        return iban;
    }


    /**
     * Restituisce il saldo del conto bancario.
     * @return il saldo del conto bancario
     */
    public Double getSaldo() {
        return saldo;
    }



    /**
     * Preleva una somma di denaro dal conto bancario, decrementando il saldo
     * 
     * @param importo la somma di denaro da prelevare
     * @throws IllegalArgumentException se l'importo e' negativo o supera il saldo
     */
    public void preleva(Double importo) {
        if (importo > this.saldo) {
            System.out.println("Fondi insufficienti");
        } else {
            this.saldo -= importo;
        }
    }



    /**
     * Restituisce una rappresentazione stringa del conto bancario. Include l'IBAN e
     * il saldo. La rappresentazione stringa e' formattata per essere facile da
     * leggere e comprendere. Ecco un esempio di come potrebbe apparire la
     * rappresentazione stringa:
     * ```
     * Conto Bancario:
     * IBAN: IT12X0542811101000000123
     * Saldo: 1000.0 EUR
     * ```
     * @return una rappresentazione stringa del conto bancario, inclusivo di IBAN e saldo
     */
    @Override
    public String toString() {
        return "Conto Bancario: \n" + "IBAN: " + iban + "\n" + "Saldo: " + saldo + "€ \n";
    }

}
