package examen.de.recuperacion;

import java.util.Scanner

/**
 *
 * @author TARDE
 */
public class ExamenDeRecuperacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner (System.in);
        
        System.out.println("bienvenido los precios por vehiculo son, "
                + "1500$ hora moto, "
                + "3000$ hora automovil, "
                + "5000$ hora camioneta"
                + "si el vehiculo permanece mas de las 8 horas sera sancionado con un recargo del 10% sobre el total");
        
        
        
        System.out.print("cuantos vehiculos va a registrar:");
        int vehiculos = entrada.nextInt();
        
                for (int i = 1; i <= 3; i++){
        System.out.print("que tipos de vehiculo: ");
        String vehiculo = entrada.next();

                }
               
        
        System.out.print("ingrese las horas de permanencia: ");
        int horas = entrada.nextInt();
        
        
        int moto = 1500;
        int automovil = 3000;
        int camioneta = 5000;
        
                
        
        
        
        
        
        
        
        
                }

}
