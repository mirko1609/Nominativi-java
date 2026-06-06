import java.util.Scanner;

public class nominativi{
	public static void main(String[] args){
		
		String nome;
		String ricerca;
		int contatore = 0;
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Inserisci nome da cercare: ");
		ricerca = input.nextLine();
		System.out.println("=== Inserisci lista di nomi ('fine per terminare') ===");
		while(true){
			
			System.out.print("Inserisci nome: ");
			nome = input.nextLine();
			
			if(nome.equals(ricerca)){
				contatore += 1;
			}
			
			if(nome.equals("fine")){
				
				System.out.println("Il nome " + ricerca + " compare " + contatore + " volte");
				break;
			}
		}
		input.close();
	}
}
