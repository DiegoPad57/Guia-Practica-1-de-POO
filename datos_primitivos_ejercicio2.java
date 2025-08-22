/* 
Cree una clase llamada “Datos primitivos”, dentro de esta cree su respectivo método
main y declare 5 variables locales (usted decide el nombre de estas) que UNICAMENTE
sean del tipo de dato primitivo (máximo 1 por cada tipo de dato), muestre el
contenido de las variables en consola.
Debe tener en cuenta (guíese por los colores):
➢ Texto azul oscuro: Usted debe adaptar el nombre que le coloqué entre comillas
para que sea un identificador que cumpla con las reglas de los identificadores.
➢ Texto verde: Esto quiere decir que NO pueden ser de tipo String.
*/

class datos_primitivos_ejercicio2
{
	public static void main(String[]args)
	{
      
		int edad=28;
		float promedioAcademico=8.5f;
		double notafinalPOO = 9.5;
		boolean Graduado = false;
		char inicialApellido='R';
		
		System.out.println("edad del estudiante: "+ edad);
		System.out.println("Promedio academico: "+ promedioAcademico );
		System.out.println("nota final de POO: "+ notafinalPOO );
		System.out.println("esta graduado?: "+ Graduado );
		System.out.println("inicial del apellido del estudiante: " + inicialApellido );
		 
    }	 
}