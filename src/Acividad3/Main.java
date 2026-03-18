package Acividad3;

public class Main {

	public static void main(String[] args) {
		
		
		//Persona con parametros
		
		Personas persona1 = new Personas( "Melli", "Villarubia", 16, 49427624, false);
	    //(String nombre, String apellidos, int edad, int numeroDni, boolean casado)
	
	    System.out.println("Datos de la persona:" + persona1.getNombre());
	    persona1.mostrarDatos();
	
	    System.out.println("---------------------------------");
	    
	    //Persona sin parametros
	    
	    Personas persona2 = new Personas();
	    
	    persona2.setNombre("Melli 2");
	    persona2.setApellidos("Villarubia 2");
	    persona2.setEdad(16);
	    persona2.setNumeroDni(49467820);
	    persona2.setCasado(false);
	    
	    System.out.println("Datos de la persona:"+  persona2.getNombre());
	    persona2.mostrarDatos();
	}
}
