package ec.edu.ups.agendatelefonica;

import ec.edu.ups.agendatelefonica.clases.OperadoraTelefonica;
import ec.edu.ups.agendatelefonica.clases.Persona;
import ec.edu.ups.agendatelefonica.clases.Telefono;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class AgendaTelefonica {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // MENU
        
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
        ArrayList<Persona> personas = new ArrayList();
        String continuar = "N";
        
        int opcion = 0;
        do {
            System.out.println("\nMENU ");
            System.out.println("1. Registrar Contacto");
            System.out.println("2. Registrar Operadora");
            System.out.println("3. Registrar Teléfono (no implementar)");
            System.out.println("4. Salir");
            
            System.out.print("Seleccione una opción: ");
            
            opcion = entrada.nextInt();
            entrada.nextLine();
            
            if (opcion == 1) {
                
                do{
                    System.out.println("\nRegistro de contacto\n");
                    System.out.print("Ingrese la cedula: ");
                    String cedula = entrada.nextLine();

                    System.out.print("Ingrese el nombre: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Ingrese el año de nacimiento: ");
                    int anio = entrada.nextInt();

                    System.out.print("Ingrese el mes de nacimiento: ");
                    int mes = entrada.nextInt();

                    System.out.print("Ingrese el1"
                            + " dia de nacimiento: ");
                    int dia = entrada.nextInt();
                    entrada.nextLine();

                    Date fecha = new Date(anio - 1900, mes - 1, dia);

                    Persona personita = new Persona();
                    personita.setCedula(cedula);
                    personita.setNombre(nombre);
                    personita.setFechaNacimiento(fecha);

                    personas.add(personita);
                    
                    System.out.println("¿Desea ingresar otro contacto? (S/N)");
                    continuar = entrada.next();
                    entrada.nextLine();

                } while (continuar.equalsIgnoreCase("S"));
                for (Persona personita : personas) {
                    System.out.println("\nContacto registrado: ");
                    System.out.println(personita);
                }
            
            } else if (opcion == 2){
                    
                do {
                    System.out.println("\nRegistro de operadora\n");
                    System.out.print("Ingresar código: ");
                    int codigo = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Ingresar nombre: ");
                    String nombre = entrada.nextLine();

                    OperadoraTelefonica operadora = new OperadoraTelefonica();
                    operadora.setCodigo(codigo);
                    operadora.setNombre(nombre);

                    operadoras.add(operadora);

                    System.out.println("¿Desea ingresar otra operadora? (S/N)");
                    continuar = entrada.next();

                } while (continuar.equalsIgnoreCase("S"));
                for (OperadoraTelefonica operadorita : operadoras) {
                    System.out.println("\nOperadora registrada:");
                    System.out.println(operadorita);
                }
              
            } else if (opcion == 3) {
                System.out.println("\nOpción por implementar\n");

            } else if (opcion == 4) {
                System.out.println("\nUsted ha salido del programa\n");

            } else {
                System.out.println("\nOpción no valida\n");
            }

        } while (opcion != 4);
    }
}

/**
         * Date fechaDeNacimientoUno = new Date(2000, 0, 15);
        Persona personaUno = new Persona("010101", "Pepito Perez", fechaDeNacimientoUno);        
        OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1, "Claro");
        
        Telefono telefonoUno = new Telefono(991275411, "Movil", personaUno, operadoraUno);
        imrpimir todos los datos del telefono, incluyendo datos completos de la persona y telefonica
        System.out.println("Datos del Telefono Uno: " + telefonoUno);
*/


/**
 * // Mostrar datos
        System.out.println("DATOS DE LA PERSONA");
        System.out.println("Cédula: " + telefonoUno.getUnaPersona().getCedula());
        System.out.println("Nombre: " + telefonoUno.getUnaPersona().getNombre());
        System.out.println("Fecha de nacimiento: " + telefonoUno.getUnaPersona().getFechaNacimiento());
        
        System.out.println("\nDATOS DEL TELEFONO");
        System.out.println("Número: " + telefonoUno.getNumero());
        System.out.println("Tipo: " + telefonoUno.getTipo());

        System.out.println("\nDATOS DE LA OPERADORA");
        System.out.println("Código: " + telefonoUno.getUnaOperadora().getCodigo());
        System.out.println("Nombre: " + telefonoUno.getUnaOperadora().getNombre());
    
        System.out.println("Datos del telefono Uno:  " + telefonoUno);
        
        ArrayList <OperadoraTelefonica> operadoras = new ArrayList(); 
        Scanner entrada = new Scanner(System.in);
        String continuar = "N";
 */