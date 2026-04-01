package IF2;

import java.util.Random;
import java.util.Scanner;

public class CobrancaPenalti {
	public static void main(String[] args) {
		int cantocobrador, cantogoleiro;

		Random aleatorio = new Random();
		Scanner ler = new Scanner(System.in);

		cantogoleiro = aleatorio.nextInt(3) + 1;
		System.out.println("Informe o valor escolhido pelo cobrador (de 1 a 3): ");
		cantocobrador = ler.nextInt();

		ler.close();

		if (cantogoleiro == cantocobrador) {
			System.out.println("O goleiro defendeu!");
		} else {
			System.out.println("o cobrador marcou!");
		}
	}

}
