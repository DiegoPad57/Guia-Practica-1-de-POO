/*
Cree una clase llamada “Computadora” con su respectivo método main, aplique la
abstracción para declarar 4 variables (atributos) y asígnele valores para mostrarlos en
consola.
*/

class Computadora
{
	public static void main(String[]args)
	{
		String marca = "HP";
		String procesador = "intel core i5-12450H";
		int almacenamiento = 500;
		int memoriaRAM = 16;
		
		System.out.println("Marca de la computadora: " + marca);
		System.out.println("Procesador de la computadora: " + procesador);
		System.out.println("Almacenamiento de la computadora: " + almacenamiento + " GB");
		System.out.println("Memoria Ram de la computadora: " + memoriaRAM + " GB");
	}
}