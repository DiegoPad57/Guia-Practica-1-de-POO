/*
Cree una clase con su respectivo método main, dentro de esta clase creada declare las
constantes para su nombre y número de carnet, debe mostrarlos en pantalla.
Adicional a lo anterior cree 5 variables y asígnele valores, estás variables deben ser:
➢ 2 de tipo entero.
➢ 2 de tipo Real.
➢ 1 de tipo booleano.
Realice 3 operaciones (básicas o de comparación) con las variables declaradas
anteriormente, muestre el resultado en pantalla y utilice secuencias de escape para
que se vea ordenado.
*/

class ejercicio5
{
	public static void main(String[]args)
	{
		final String ESTUDIANTE1 = "Diego Alejandro Padilla Melara";
		final String ESTUDIANTE2 = "Veronica Michelle Diaz Alvarado";
		final String CARNET1 = "25-1907-2025";
		final String CARNET2 = "25-1264-2025";
		
		int entero1 = 10;
		int entero2 = 25;
		double real1 = 24.5;
		double real2 = 30.8;
		boolean mayor = true;
		
		System.out.println("\nDatos de los estudiantes:\n" + ESTUDIANTE1 + "\t carnet:" + CARNET1 + "\n" + ESTUDIANTE2 + "\t carnet: " + CARNET2);
		System.out.println("\nVariables:\nEntero 1:\t" + entero1 + "\nEntero 2:\t" + entero2 + "\nReal 1:\t\t" + real1 + "\nReal 2:\t\t" + real2 + "\nBool:\t\t" + mayor);
		System.out.println("\nOperaciones:");
		System.out.println(entero1 + real2);
		System.out.println(real2 / entero1);
		System.out.println(real1 == real2);
		
	}
}