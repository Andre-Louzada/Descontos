/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antigo;

/**
 *
 * @author André
 */
public class Item {
    private String nome;
    private int quantidade;
    private double valorUnitario;
    private String tipo;
    
    
    public Item(String nome, int quantidade, double valorUnitario, String tipo){
        this.nome = nome;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.tipo = tipo;
    }
    
    public double getValorTotal(){
        return valorUnitario * quantidade;
    }
    
    public String getTipo(){
        return tipo;
    }
    @Override
    public String toString(){
        return "";
    }
}
