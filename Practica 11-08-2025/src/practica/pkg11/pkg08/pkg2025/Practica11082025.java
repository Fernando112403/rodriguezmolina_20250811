/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica.pkg11.pkg08.pkg2025;

/**
 *
 * @author Fernando
 */
public class Practica11082025 {

     static int dias, horas, minutos, segundos;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int totalSegundos = 91113;
        convertirSegundos(totalSegundos);
        mostrarResultado(totalSegundos);
    }
    
    public static void convertirSegundos(int totalSegundos) {
        dias = totalSegundos / 86400;  
        
        int resto = totalSegundos % 86400;
        
        horas = resto / 3600;          
        resto = resto % 3600;
        
        minutos = resto / 60;         
        segundos = resto % 60;
    }
    
    public static void mostrarResultado(int totalSegundos) {
        System.out.println(totalSegundos + " segundos equivalen a: ");
        System.out.println(dias + " día(s), " + horas + " hora(s), " 
                           + minutos + " minuto(s), " + segundos + " segundo(s).");
    }
    
}
