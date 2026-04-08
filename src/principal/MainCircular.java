package principal;

import listaCirc.ListaCircular;
import modelo.Produto;

public class MainCircular {
    public static void main(String[] args) {
        ListaCircular lista = new ListaCircular();

        lista.inserir(new Produto("Café", 40));
        lista.inserir(new Produto("Arroz", 25));
        lista.inserir(new Produto("Azeite", 38));
        lista.inserir(new Produto("Leite", 14));

        lista.exibir();
    }
}