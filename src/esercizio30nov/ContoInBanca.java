package esercizio30nov;

public class ContoInBanca {
	public double saldo = 0.0;
	
    public void mostraSaldoIniziale() {
    	System.out.println("Saldo iniziale :" + saldo + " euro");
     }
    
    public void versamento (double importo) {
    	saldo = saldo + importo;
    	System.out.println("Versamento: " + importo + " euro");
    	System.out.println("Saldo aggiornato " + saldo + " euro");
     }
    
    public void prelevato (double importo) {
    	saldo = saldo - importo;
    	System.out.println("Prelevato: " + importo + " euro");
    	System.out.println("Saldo aggiornato: " + saldo + " euro");
    }
    
    public void calcolaInteressi (int percentuale) {
    	double interessi = (saldo * percentuale) /100;
    	saldo = saldo + interessi;
    	System.out.println("Saldo con interessi del " + percentuale + "%: " + saldo + " euro");
    }
	
	

}
