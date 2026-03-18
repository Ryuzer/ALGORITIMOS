/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package realparadolar;

import java.util.Scanner;

/**
 *
 * @author lorenzo.hcandela
 */
public class RealparaDolar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Quantos reias gostaria de converter: ");
        float real = sc.nextFloat();
        System.out.println("Qual a cotacao atual do dolar: ");
        float cotacao = sc.nextFloat();
        
        
        float dolar = real / cotacao;
        System.out.printf("Voce possui: %.2f \n" ,dolar);
        
        
    }
    
}
