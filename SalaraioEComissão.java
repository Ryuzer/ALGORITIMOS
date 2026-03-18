/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package salaraioecomissão;

import java.util.Scanner;

/**
 *
 * @author lorenzo.hcandela
 */
public class SalaraioEComissão {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Qual foi o seu total de vendas: ");
        double TotalV = sc.nextFloat();
                
        double salario = 2000 + (TotalV * 0.15);
        System.out.printf("Seu salario foi: %.2f \n" ,salario);
    }
    
}
