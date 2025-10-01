/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.fatec.supermercado;

/**
 *
 * @author fatec-dsm2
 */
public class Supermercado {

    private String nomeProduto;
    private double precoProduto;
    private int quantProduto;
    private String codProduto;
    
    public void setNomeProduto(String nomeProduto){
        this.nomeProduto = nomeProduto;
    }
    
    public String getNomeProduto(){
        return nomeProduto;
    }
    
    public void setPrecoProduto(double precoProduto){
        this.precoProduto = precoProduto;
    }
    
    public double getPrecoProduto(){
        return precoProduto;
    }
    
    public void setQuantProduto(int quantProduto){
        this.quantProduto = quantProduto;
    }
    
    public int getQuantProduto(){
        return quantProduto;
    }
    
    public void setCodProduto(String codProduto){
        this.codProduto = codProduto;
    }
    
    public String getCodProduto(){
        return codProduto;
    }
    
    public void detalhesProduto(){
        System.out.printf("Nome do produto: " + getNomeProduto() + "\n");
        System.out.printf("Preco do produto: " + getPrecoProduto() + "\n");
        System.out.printf("Quantidade do produto: " + getQuantProduto() + "\n");
        System.out.printf("Codigo do produto: " + getCodProduto() + "\n");
        System.out.printf("---------------------------------------- \n");
    }
}
