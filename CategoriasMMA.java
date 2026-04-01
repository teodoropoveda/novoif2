package IF2;

import java.util.Scanner;

public class CategoriasMMA {
	public static void main(String[] args) {
		double peso;
		String sexo;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe seu sexo (M) Masculino e (F) Feminino: ");
		sexo = ler.next();

		System.out.println("Informe seu peso: ");
		peso = ler.nextDouble();
		ler.close();

		if (sexo.equals("M")) {
			if (peso <= 56.7) {
				System.out.println("Classificação: Peso Mosca.");
			} else if (peso >= 56.8 && peso <= 61.2) {
				System.out.println("Classificação: Peso Galo.");
			} else if (peso >= 61.3 && peso <= 65.8) {
				System.out.println("Classificação: Peso Pena.");
			} else if (peso >= 65.9 && peso <= 70.3) {
				System.out.println("Classificação: Peso Leve.");
			} else if (peso >= 70.4 && peso <= 77.1) {
				System.out.println("Classificação: Peso Meio-Médio.");
			} else if (peso >= 77.2 && peso <= 83.9) {
				System.out.println("Classificação: Peso Médio.");
			} else if (peso >= 84.0 && peso <= 93.0) {
				System.out.println("Classificação: Peso Meio-Pesado.");
			} else if (peso > 93.0) {
				System.out.println("Classificação: Peso Pesado.");
			}
		} else if (sexo.equals("F")) {
				if (peso <= 52.2) {
					System.out.println("Classificação: Peso Palha.");
				} else if (peso >= 52.3 && peso <= 56.7) {
					System.out.println("Classificação: Peso Mosca.");
				} else if (peso >= 56.8 && peso < 61.2) {
					System.out.println("Classificação: Peso Galo.");
				} else if (peso >= 61.2) {
					System.out.println("Classificação: Peso Leve.");
				}
 

		}else {
			System.out.println("Sexo inválido! ");
		}
	}

}
