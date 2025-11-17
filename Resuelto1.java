import java.util.Scanner;

public class Resuelto1 {

	public static double centigradosToFahrenheit(double temp) {
		double f;
		f = (1.8) * temp + 32;
		return f;
	}

	public static double fahrenheiToCentigrados(double temp) {
		double c;
		c = (temp - 32) / 1.8;
		return c;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String respuesta, res2 = null;

		System.out.println("Que quieres convertir, de fahrenheit a celsius o de celsius a fahrenheit o finalizar el programa");
		System.out.println("--------------------------------------------------------------------------------");

		do {
			respuesta = sc.nextLine();
			if (respuesta.equals("Fahrenheit") || respuesta.equals("fahrenheit")) {
				double fahrenheit = 0;
				System.out.println("Introduce la temperatura en fahrenheit");
				fahrenheit = sc.nextDouble();
				System.out.println("---------------------------------------");
				System.out.println(fahrenheiToCentigrados(fahrenheit) + " grados celsius");
				System.out.println("-----------------------------------------------------");
			} else if (respuesta.equals("Celsius") || respuesta.equals("celsius")) {
				double celsius = 0;
				System.out.println("Introduce la temperatura en celsius");
				celsius = sc.nextDouble();
				System.out.println("---------------------------------------");
				System.out.println(centigradosToFahrenheit(celsius) + " grados fahrenheit");
				System.out.println("-----------------------------------------------------");
			} else if (respuesta.equals("finalizar") || respuesta.equals("Finalizar")) {
				System.out.println("Adios");
			}
			else {
				System.out.println("eres gilipollas tienes que elegir una opcion buena");
				System.out.println("--------------------------------------------------");
			}

			System.out.println("Quieres hacer otro proceso?");
			res2 = sc.next();

		} while (res2.equals("Si") || res2.equals("si"));

	}

}
