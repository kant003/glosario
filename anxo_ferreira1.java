import java.util.Scanner;

public class Propuesto11 {

	public static int numeroDePibes(double kilosP, double kilosC) {
		int numDef = 0;
		if (kilosP >= 1 && kilosC >= 0.5) {
			double numPP = kilosP / 1;
			double numPC = kilosC / 0.5;
			if (numPP > numPC) {
				numDef = (int) numPC * 3;
			} else if (numPC > numPP) {
				numDef = (int) numPP * 3;
			} else if (numPP == numPC) {
				numDef = (int) numPP * 3;
			}
		}
		return numDef;
	}

	public static void main(String[] args) {

		double chocos = 0, patatas = 0;
		Scanner sc = new Scanner(System.in);

		System.out.println("Mete el numero de kilos de patatas");
		patatas = sc.nextDouble();
		System.out.println("Mete el numero de kilos de chocos");
		chocos = sc.nextDouble();

		System.out.println("Pueden comer " + numeroDePibes(patatas, chocos) + " personas");

	}

}
