package org.example.model;

public class Produto {
    private int id;
    private String nome;
    private int qtd;

    Produto(int id , String nome , int qtd){
        this.id = id;
        this.nome = nome;
        this.qtd = qtd;
    }
    
    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public int getQtd(){
        return this.qtd;
    }
    public void setQtd(int qtd){
        this.qtd = qtd;
    }
}
