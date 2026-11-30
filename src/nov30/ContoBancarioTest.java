package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		ContoBancario conto = new ContoBancario();
		
		conto.saldo = 3000;
		System.out.println("saldo iniziale: " +conto.saldo+ " euro");
		conto.versamento(850);
		conto.prelievo(200);
		conto.interessi(3);
		
		

	}

}
