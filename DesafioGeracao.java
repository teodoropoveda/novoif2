package IF2;

import java.util.Scanner;

public class DesafioGeracao {
	public static void main(String[] args) {
		int ano;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe o ano de nascimento: ");
		ano = ler.nextInt();
		ler.close();

		if (ano >= 1946 && ano <= 1964) {
			System.out.println("Você pertence a geração: Baby Boomers.");
		} else if (ano >= 1965 && ano <= 1980) {
			System.out.println("Você pertence a geração: X.");
		} else if (ano >= 1981 && ano <= 1996) {
			System.out.println("Você pertence a geração: Millenial/Y.");
		} else if (ano >= 1997 && ano <= 2010) {
			System.out.println("Você pertence a geração: Z.");
		} else if (ano > 2010) {
			System.out.println("Você pertence a geração: Alpha.");
		} else {
			System.out.println("Você não pertence a nenhuma geração.");
		}
	}

}
