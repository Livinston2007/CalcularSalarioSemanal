/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calcularsalariosemanal;
import java.util.Scanner;
/**
 *
 * @author raul5
 */


public class CalcularSalarioSemanal {

    
    public static double calcularSalario(double horas, double pago) {
        return horas * pago;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese las horas trabajadas en la semana: ");
        double horas = sc.nextDouble();

        System.out.print("Ingrese el pago por hora: ");
        double pago = sc.nextDouble();

        
        double salarioTotal = calcularSalario(horas, pago);

        
        
        System.out.println("El salario semanal total es: $" + salarioTotal);
        
        
        sc.close();
    }
}