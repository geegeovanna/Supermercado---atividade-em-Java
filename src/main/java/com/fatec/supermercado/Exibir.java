/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fatec.supermercado;
import java.util.Scanner;
/**
 *
 * @author fatec-dsm2
 */
public class Exibir {
    public static void main (String[] args){
        
        Scanner entrada = new Scanner(System.in);
        
        Supermercado supermercados[] = new Supermercado[3];
        
        for(int i=0; i < 3; i++){
            Supermercado sm = new Supermercado();
            
            System.out.println("Digite o nome do produto: ");
            sm.setNomeProduto(entrada.nextLine());
            
            System.out.println("Digite o preco do produto: ");
            sm.setPrecoProduto(entrada.nextDouble());
            
            System.out.println("Digite a quantidade do produto: ");
            sm.setQuantProduto(entrada.nextInt());
            entrada.nextLine();
            
            System.out.println("Digite o codigo do produto: ");
            sm.setCodProduto(entrada.nextLine()); 
            
            supermercados[i] = sm;
        }
        
        for(int i=0; i < 3; i++){
            supermercados[i].detalhesProduto();
        }
    }
}
