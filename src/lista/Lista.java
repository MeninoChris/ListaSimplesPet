package lista;

import modelo.Produto;

public class Lista {
    private No inicio, aux;

    public void inserir(Produto produto) {
        No novo = new No(produto, null);

        if (inicio == null) {
            inicio = novo;
            aux = novo;
        } else {
            aux.setProx(novo);
            aux = novo;
        }
    }

    public void exibir() {
        No e = inicio;
        while (e != null) {
            System.out.println(e.getProduto());
            e = e.getProx();
        }
    }

    // contar nós
    public int contarNos() {
        int cont = 0;
        No e = inicio;

        while (e != null) {
            cont++;
            e = e.getProx();
        }
        return cont;
    }

    // inserir entre primeiro e último
    public boolean inserirMeio(Produto produto) {
        if (inicio == null || inicio.getProx() == null) return false;

        No novo = new No(produto, null);
        novo.setProx(inicio.getProx());
        inicio.setProx(novo);

        return true;
    }
}