package esercizio30nov;

public class ContoInBancaTest {

	public static void main(String[] args) {
		ContoInBanca conto1 = new ContoInBanca();
		conto1.saldo = 1500.0;
		conto1.mostraSaldoIniziale();
		conto1.versamento(400.0);
		conto1.prelevato(300.0);
		conto1.calcolaInteressi(5);
		
		System.out.println();
		
		ContoInBanca conto2 = new ContoInBanca();
		conto2.saldo = 8600.0;
		conto2.mostraSaldoIniziale();
		conto2.prelevato(900.0);
		conto2.versamento(4000);
		conto2.calcolaInteressi(10);
		
		

	}

}
