package com.example;

import java.math.BigDecimal;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) {
		System.out.println("what is a hight tier god to a true dreamer");

		// Ya, en este mismo momento se puede crear una instancia, es decir, un objeto
		// Empleado, aunque la clase empleado esta vacia.
		// Pero Empleado hereda de Persona, y aunque explicitamente no se vea
		// tanto la clase Persona, como la clase Empleado, tienen un constructor
		// por defecto, sin parametros, que dejara de tener cuando se cree otro
		// constructor

		System.err.println("quiero queque");

		Empleado empleado1 = new Empleado();

		empleado1.setNombre("miguel");
		empleado1.setPrimerApellido("manaira");

		/*
		 * Si quisieramos crear un empleado que en el mismo momento de su creacion
		 * pudiesemos pasarle todas las propiedades de la clase Persona
		 */

		Empleado empleado2 = new Empleado("marvel", "dreamer", "mimimi", Genero.WASAAAA);

		Empleado empleado3 = new Empleado(new BigDecimal(100000.25), Departamento.RRHH);

		// ejrcicio 1 del viernes 12 de junio: al empleado 3 agregarle como nombre
		// miguel angel genero hombre y mostrar por consola los datos del empleado 3

		Empleado empleado4 = new Empleado("miguel", null, null, Genero.HOMBRE);

		empleado4.setNombre("miguel");
		empleado4.setGenero(Genero.WASAAAA);
		
		
		
		System.out.println("yo"  + empleado4.getNombre());
		System.out.println("yoyoyo"  + empleado4.getGenero());
		System.out.println("yoyoyo"  + empleado4.getSalario());
		System.out.println("yoyoyo"  + empleado4.getDepartamento());
		System.out.println("yoyoyo"  + empleado4.getPrimerApellido());
		
		
		
		
		
		System.out.println(  empleado4.toString());
		
		
		Empleado empleado5 = new Empleado("BORT", "BART", "SIMSO", Genero.WASAAAA,
				new BigDecimal(128998.22), Departamento.INFORMATICA);
		
		System.out.println(empleado5);
		
		
		//mostrar el horario de comida 4
		
		empleado5.muestraHorarioDeComida();
		
	}
}
