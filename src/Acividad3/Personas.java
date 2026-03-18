package Acividad3;

public class Personas {

	String nombre;
	String apellidos;
    
	int edad;
	int numeroDni;
    
	boolean casado;
	
	//Constructor vacio
     public Personas() {	
		
	}

     
     
     public Personas(String nombre, String apellidos, int edad, int numeroDni, boolean casado) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
		this.numeroDni = numeroDni;
		this.casado = casado;
	}



	 //SETTERS Y GETTERS
	
     public String getNombre() {
		 return nombre;
	 }

	 public void setNombre(String nombre) {
		 this.nombre = nombre;
	 }

	 public String getApellidos() {
		 return apellidos;
	 }

	 public void setApellidos(String apellidos) {
		 this.apellidos = apellidos;
	 }

	 public int getEdad() {
		 return edad;
	 }

	 public void setEdad(int edad) {
		 this.edad = edad;
	 }

	 public int getNumeroDni() {
		 return numeroDni;
	 }

	 public void setNumeroDni(int numeroDni) {
		 this.numeroDni = numeroDni;
	 }

	 public boolean isCasado() {
		 return casado;
	 }

	 public void setCasado(boolean casado) {
		 this.casado = casado;
	 }
	
	 @Override
		public String toString() {
			return "Persona [nombre=" + nombre + ", apellidos=" + apellidos + ", numeroDni=" + numeroDni + ", casado=" + casado
					 + "]";
		}
	 
     
     public void mostrarDatos() {
    	 System.out.println(toString() );
		
	}
}
