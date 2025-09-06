/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.bsi.progr2.model.grafos;

/**
 *
 * @author Douglas
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("\n=== Grafo (A) Direcionado e Ponderado ===");
        Grafos grafoA = new Grafos(true, true);

        // Vértices
        grafoA.adicionarVertice("A");
        grafoA.adicionarVertice("B");
        grafoA.adicionarVertice("C");
        grafoA.adicionarVertice("D");

        // Arestas: A->B (5), B->C (2), A->D (7)
        grafoA.adicionarAresta("A", "B", 5);
        grafoA.adicionarAresta("B", "C", 2);
        grafoA.adicionarAresta("A", "D", 7);

        grafoA.mostrarGrafo();

        // Tente remover o vértice B (deve falhar e listar arestas bloqueadoras).
        System.out.println("\nTentando remover o vértice B...");
        grafoA.removerVertice("B");

        // Remova a aresta A->B e tente remover B de novo (ainda não deve, pois tem B->C).
        System.out.println("\nRemovendo aresta A->B e tentando remover B novamente...");
        grafoA.removerAresta("A", "B");
        grafoA.removerVertice("B");

        // Remova B->C e remova B (agora remove).
        System.out.println("\nRemovendo aresta B->C e tentando remover B novamente...");
        grafoA.removerAresta("B", "C");
        grafoA.removerVertice("B");

        // Grafo final.
        System.out.println("\nMostrando o grafo (A) final:");
        grafoA.mostrarGrafo();

        // (B) Não direcionado e não ponderado
        System.out.println("\n=== Grafo (B) Não Direcionado e Não Ponderado ===");
        Grafos grafoB = new Grafos(false, false);

        // Vértices: Carlos, Beto, Daniel, Ana, Eduardo, Felipe
        grafoB.adicionarVertice("Carlos");
        grafoB.adicionarVertice("Beto");
        grafoB.adicionarVertice("Daniel");
        grafoB.adicionarVertice("Ana");
        grafoB.adicionarVertice("Eduardo");
        grafoB.adicionarVertice("Felipe");

        // Arestas: Carlos–Daniel, Carlos–Eduardo, Beto–Ana, Beto–Eduardo, Daniel–Felipe, Ana–Felipe, Eduardo–Felipe
        grafoB.adicionarAresta("Carlos", "Daniel", 0);
        grafoB.adicionarAresta("Carlos", "Eduardo", 0);
        grafoB.adicionarAresta("Beto", "Ana", 0);
        grafoB.adicionarAresta("Beto", "Eduardo", 0);
        grafoB.adicionarAresta("Daniel", "Felipe", 0);
        grafoB.adicionarAresta("Ana", "Felipe", 0);
        grafoB.adicionarAresta("Eduardo", "Felipe", 0);

        grafoB.mostrarGrafo();

        // Remova a aresta Carlos–Daniel (verifique que removeu ida e volta).
        System.out.println("\nRemovendo aresta Carlos–Daniel...");
        grafoB.removerAresta("Carlos", "Daniel");
        grafoB.mostrarGrafo();

        // Tente remover Eduardo (deve falhar e listar as conexões).
        System.out.println("\nTentando remover o vértice Eduardo...");
        grafoB.removerVertice("Eduardo");

        // Remova todas as arestas incidentes a Eduardo e remova Eduardo.
        System.out.println("\nRemovendo arestas incidentes a Eduardo e tentando remover Eduardo novamente...");
        grafoB.removerAresta("Carlos", "Eduardo");
        grafoB.removerAresta("Beto", "Eduardo");
        grafoB.removerAresta("Eduardo", "Felipe");
        grafoB.removerVertice("Eduardo");

        // Grafo final.
        System.out.println("\nMostrando o grafo (B) final:");
        grafoB.mostrarGrafo();
    }
}
