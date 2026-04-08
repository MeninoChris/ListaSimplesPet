package listaCirc;

import modelo.Produto;

public class NoCircular {
    private Produto produto;
    private NoCircular prox;

    public NoCircular(Produto produto) {
        this.produto = produto;
    }

    public Produto getProduto() { return produto; }
    public NoCircular getProx() { return prox; }
    public void setProx(NoCircular prox) { this.prox = prox; }
}