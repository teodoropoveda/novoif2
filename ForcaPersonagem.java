package IF2;

import java.util.Scanner;

public class ForcaPersonagem {
	public static void main(String[] args) {
		int forca;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe a força de seu personagem: ");
		forca = ler.nextInt();
		ler.close();

		if (forca >= 1 && forca <= 20) {
			System.out.println("Sua classificação é: Iniciante.");
		} else if (forca >= 21 && forca <= 50) {
			System.out.println("Sua classificação é: Guerreiro.");
		} else if (forca >= 51 && forca <= 80) {
			System.out.println("Sua classificação é: Elite.");
		} else if (forca >= 81 && forca <= 100) {
			System.out.println("Sua classificação é: Lendário.");
		} else {
			System.out.println("ERRO. Insira um valor válido.");
		}
	}

}
