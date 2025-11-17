public class EjemploEnumerado {

	public enum diaSemana{
		LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
	}
	
	public static void main(String[] args) {
		
		//declaro una variable tipo diaSemana
		diaSemana miFiesta;
		
		//asigno valor a la variable miFiesta
		miFiesta= diaSemana.JUEVES;
	
		//declaro variable miCumple de tipo meses
		Meses miCumple;
		
		//asignamos un valor a la variable micumple
		miCumple=Meses.JUNIO;
		
		enum color{
			VERDE, AZUL, ROJO;
		}
		
		color colorFavorito;
		colorFavorito=color.ROJO;
		System.out.println("mi color favorito es " +colorFavorito);
		
		switch(miFiesta){
		case LUNES:
			System.out.println("empezar la semana");
			break;
		case VIERNES:
			System.out.println("por fin viernes");
			break;
		default:
			System.out.println("otro dia mas");
		}
		
		//primer foreach, imprimes todos los valores que tiene el enumerado meses uno por linea
		for(Meses meses: Meses.values()) {
			System.out.println("Mes: " +meses);
		}
		
	}
	
	
	
}