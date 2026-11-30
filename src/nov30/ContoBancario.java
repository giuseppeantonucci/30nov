package nov30;

public class ContoBancario {

    double saldo;

    public void versamento(double importo) {

        saldo = saldo + importo;

        System.out.println("Versamento: " + importo + " euro");
        System.out.println("Saldo aggiornato: " + saldo + " euro");
    }

    public void prelievo(double importo) {

        saldo = saldo - importo;

        System.out.println("Prelievo: " + importo + " euro");
        System.out.println("Saldo aggiornato: " + saldo + " euro");
    }

    public void interessi(double percentuale) {

        saldo = saldo + (saldo * percentuale / 100);

        System.out.println("Saldo con interesse del " 
                + percentuale + "%: " + saldo + " euro");
    }
}