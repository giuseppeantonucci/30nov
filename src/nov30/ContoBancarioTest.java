package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		ContoBancario conto = new ContoBancario();
		
		conto.saldo = 1000;
		System.out.println("saldo iniziale: " +conto.saldo+ " euro");
		conto.versamento(500);
		conto.prelievo(200);
		conto.interessi(3);
		 
		System.out.println();
		 
		ContoBancario conto2 = new ContoBancario();
		conto2.saldo = 5000;
		System.out.println("saldo iniziale:" +conto2.saldo+ " euro");
		conto.versamento(700);
		conto.prelievo(150);
		conto.interessi(3);
		
		
	}

}
