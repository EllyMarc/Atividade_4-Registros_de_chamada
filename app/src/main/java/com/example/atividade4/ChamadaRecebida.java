package com.example.atividade4;

public class ChamadaRecebida {
    private int id;
    private String numero;
    private String nome;
    private int qntLigacoes;

    public ChamadaRecebida(int id, String numero, String nome, int qntLigacoes){
        this.id = id;
        this.numero = numero;
        this.nome = nome;
        this.qntLigacoes = qntLigacoes;
    }

    public int getId(){
        return id;
    }

    public String getNumero(){
        return numero;
    }

    public String getNome(){
        return nome;
    }

    public int getQntLigacoes(){
        return qntLigacoes;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setQntLigacoes(){
        qntLigacoes++;
    }
}