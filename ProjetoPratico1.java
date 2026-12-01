import java.util.Scanner;

public class ProjetoPratico1 {
	public static void main(String[] args) {
		// Teclado e nomes
		
		Scanner teclado = new Scanner (System.in);
		String n1 = "Lara Prüess Martins";
		String n2 = "Henrique Van Den Boom";
		String n3 = "Vinicius Chapieski";
		int i;
		
		//Scanner
		
		System.out.print("Escreva sua frase: ");
		String Frase = teclado.nextLine();
		System.out.print("\n");
		
		// Todas as strings
		
		System.out.println("Nome 1: " + n1);
		System.out.println("Nome 2: " + n2);
		System.out.println("Nome 3: " + n3);
		System.out.println("Frase: " + Frase);
		
		//1ª ordem alfabética
		
		System.out.println("\n--- Ordem alfabética ---\n");
		
		if(n1.compareTo(n2) <= 0 && n1.compareTo(n3) <= 0) {
			System.out.println(n1);
			if(n2.compareTo(n3) <= 0) {
				System.out.println(n2);
				System.out.println(n3);
			}
				else{
					System.out.println(n3);
					System.out.println(n2);
			}
		}
		else if(n2.compareTo(n1) <= 0 && n2.compareTo(n3) <= 0) {
		    System.out.println(n2);
		    if(n1.compareTo(n3) <= 0) {
		        System.out.println(n1);
		        System.out.println(n3);
		    } else {
		        System.out.println(n3);
		        System.out.println(n1);
		    }
		}
		else {
		    System.out.println(n3);
		    if(n1.compareTo(n2) <= 0) {
		        System.out.println(n1);
		        System.out.println(n2);
		    } else {
		        System.out.println(n2);
		        System.out.println(n1);
		    }
		}
		
		//1ª Ordem decrescente
		
		System.out.println("\n--- Ordem Decrescente ---\n");
		
		if(n1.length() > n2.length() && n1.length() > n3.length()) {
			System.out.println(n1);
			if(n2.length()>n3.length()) {
				System.out.println(n2);
				System.out.println(n3);
			}
				else{
					System.out.println(n3);
					System.out.println(n2);
			}
		}
		else if(n2.length() > n1.length() && n2.length()>n3.length()) {
		    System.out.println(n2);
		    if(n1.length()>n3.length()) {
		        System.out.println(n1);
		        System.out.println(n3);
		    } else {
		        System.out.println(n3);
		        System.out.println(n1);
		    }
		}
		else {
		    System.out.println(n3);
		    if(n1.length()>n2.length()) {
		        System.out.println(n1);
		        System.out.println(n2);
		    } else {
		        System.out.println(n2);
		        System.out.println(n1);
		    }
		}
		//2ª ultimas três letra da frase
		
        System.out.println("\n--- Sufixos (3 últimas letras): ---\n");

        String ultimas1 = n1.substring(n1.length() - 3);
        System.out.println(n1 + " -> " + ultimas1.toUpperCase());

        String ultimas2 = n2.substring(n2.length() - 3);
        System.out.println(n2 + " -> " + ultimas2.toUpperCase());

        String ultimas3 = n3.substring(n3.length() - 3);
        System.out.println(n3 + " -> " + ultimas3.toUpperCase());
		
        //3º Iniciais do nome
        
        String iniciais = "";
        iniciais = iniciais+n1.charAt(0);

        System.out.println("\n--- Iniciais da equipe: ---\n");

        for(i=1;i<n1.length();i++) {
        	if(n1.charAt(i)==' ') {
        		iniciais = iniciais+n1.charAt(i+1);
        	}
        }

        System.out.println(iniciais);

        iniciais = "";
        iniciais = iniciais+n2.charAt(0);

        for(i=1;i<n2.length();i++) {
        	if(n2.charAt(i)==' ') {
        		iniciais = iniciais+n2.charAt(i+1);
        	}
        }

        System.out.println(iniciais);

        iniciais = "";
        iniciais = iniciais+n3.charAt(0);

        for(i=1;i<n3.length();i++) {
        	if(n3.charAt(i)==' ') {
        		iniciais = iniciais+n3.charAt(i+1);
        	}
        }

        System.out.println(iniciais);   
        
		//4º quantidade de "a" pós vogal
		
		System.out.println("\n--- quantidade de 'a' em seguida de uma vogal na frase: ---\n");
		
		int contador = 0;
		String fraseCont = new String("");
		fraseCont = fraseCont + Frase.toLowerCase();
		
		for(i=0;i<fraseCont.length() - 1;i++) {
			char atual = fraseCont.charAt(i);
			char proximo = fraseCont.charAt(i+1);
		
		if(atual == 'a' &&  
			(proximo == 'a' || proximo == 'e' || proximo == 'i' || proximo == 'o' || proximo == 'u')) {
			contador++;
			}
		}
		System.out.println("Quantidade: " + contador);
		
		//5ª nova linha por frase
		
		System.out.println("\n--- frase pulando linha por espaço: ---\n");
		
		Frase = Frase.replace(" ", "\n");
		System.out.println(Frase);
	}
}