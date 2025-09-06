/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.edu.ifpr.bsi.progr2.model.grafos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Douglas
 */
public class Grafos {
    private List<Vertice> vertices;
    private List<Aresta> arestas;
    private boolean direcionado;
    private boolean ponderado;

    public Grafos(boolean direcionado, boolean ponderado) {
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
        this.direcionado = direcionado;
        this.ponderado = ponderado;
    }

    public boolean isDirecionado() {
        return direcionado;
    }

    public boolean isPonderado() {
        return ponderado;
    }

    public void adicionarVertice(String nome) {
        if (buscarVertice(nome) == null) {
            vertices.add(new Vertice(nome));
            System.out.println("Vértice " + nome + " adicionado.");
        } else {
            System.out.println("Vértice " + nome + " já existe.");
        }
    }

    public void removerVertice(String nome) {
        Vertice verticeParaRemover = buscarVertice(nome);
        if (verticeParaRemover == null) {
            System.out.println("Vértice " + nome + " não encontrado.");
            return;
        }

        List<Aresta> arestasBloqueadoras = new ArrayList<>();
        for (Aresta aresta : arestas) {
            if (aresta.getOrigem().equals(verticeParaRemover) || aresta.getDestino().equals(verticeParaRemover)) {
                arestasBloqueadoras.add(aresta);
            }
        }

        if (!arestasBloqueadoras.isEmpty()) {
            System.out.println("Não foi possível remover o vértice " + nome + ". Arestas bloqueadoras:");
            for (Aresta aresta : arestasBloqueadoras) {
                System.out.println("- " + aresta);
            }
        } else {
            vertices.remove(verticeParaRemover);
            System.out.println("Vértice " + nome + " removido.");
        }
    }

    public void adicionarAresta(String nomeOrigem, String nomeDestino, int peso) {
        Vertice origem = buscarVertice(nomeOrigem);
        Vertice destino = buscarVertice(nomeDestino);

        if (origem == null || destino == null) {
            System.out.println("Vértice de origem ou destino não encontrado.");
            return;
        }

        int pesoReal = this.ponderado ? peso : 0;
        arestas.add(new Aresta(origem, destino, pesoReal));
        System.out.println("Aresta " + nomeOrigem + " -> " + nomeDestino + (this.ponderado ? " (peso " + peso + ")" : "") + " adicionada.");

        if (!direcionado) {
            arestas.add(new Aresta(destino, origem, pesoReal));
            System.out.println("Aresta " + nomeDestino + " -> " + nomeOrigem + (this.ponderado ? " (peso " + peso + ")" : "") + " adicionada (volta).");
        }
    }

    public void removerAresta(String nomeOrigem, String nomeDestino) {
        Vertice origem = buscarVertice(nomeOrigem);
        Vertice destino = buscarVertice(nomeDestino);

        if (origem == null || destino == null) {
            System.out.println("Vértice de origem ou destino não encontrado para remoção de aresta.");
            return;
        }

        // Remover a aresta de ida
        for (int i = 0; i < arestas.size(); i++) {
            Aresta aresta = arestas.get(i);
            if (aresta.getOrigem().equals(origem) && aresta.getDestino().equals(destino)) {
                arestas.remove(i);
                System.out.println("Aresta " + nomeOrigem + " -> " + nomeDestino + " removida.");
                break;
            }
        }

        // Se não for direcionado, remover a aresta de volta
        if (!direcionado) {
            for (int i = 0; i < arestas.size(); i++) {
                Aresta aresta = arestas.get(i);
                if (aresta.getOrigem().equals(destino) && aresta.getDestino().equals(origem)) {
                    arestas.remove(i);
                    System.out.println("Aresta " + nomeDestino + " -> " + nomeOrigem + " removida (volta).");
                    break;
                }
            }
        }
    }

    public Vertice buscarVertice(String nome) {
        for (Vertice vertice : vertices) {
            if (vertice.getValor().equals(nome)) {
                return vertice;
            }
        }
        return null;
    }

    public void mostrarVertices() {
        System.out.println("Vértices:");
        for (Vertice vertice : vertices) {
            System.out.println("- " + vertice.getValor());
        }
    }

    public void mostrarArestas() {
        System.out.println("Arestas:");
        for (Aresta aresta : arestas) {
            System.out.println("- " + aresta);
        }
    }

    public void mostrarGrafo() {
        System.out.println("\n--- Informações do Grafo ---");
        System.out.println("Tipo: " + (direcionado ? "Direcionado" : "Não Direcionado") +
                           ", " + (ponderado ? "Ponderado" : "Não Ponderado"));
        mostrarVertices();
        mostrarArestas();
        System.out.println("----------------------------\n");
    }
}
