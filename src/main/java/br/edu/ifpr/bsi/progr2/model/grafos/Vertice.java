/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.bsi.progr2.model.grafos;

/**
 *
 * @author Douglas
 */
public class Vertice {
    private String valor;

    @Override
    public String toString() {
        return "Vertice{" + "valor=" + valor + '}';
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Vertice(String valor) {
        this.valor = valor;
    }
}
