package listaCirc;

import modelo.Produto;

public class ListaCircular {
    private NoCircular inicio, aux;

    public void inserir(Produto produto) {
        NoCircular novo = new NoCircular(produto);

        if (inicio == null) {
            inicio = novo;
            aux = novo;
            aux.setProx(inicio);
        } else {
            aux.setProx(novo);
            aux = novo;
            aux.setProx(inicio);
        }
    }

    public void exibir() {
        if (inicio == null) return;

        NoCircular e = inicio;

        do {
            System.out.println(e.getProduto());
            e = e.getProx();
        } while (e != inicio);
    }
}