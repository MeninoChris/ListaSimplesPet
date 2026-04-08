package principal;

import lista.Lista;
import modelo.Produto;

public class MainLista {
    public static void main(String[] args) {
        Lista lista = new Lista();

        lista.inserir(new Produto("Café", 40));
        lista.inserir(new Produto("Arroz", 25));
        lista.inserir(new Produto("Azeite", 38));

        lista.exibir();

        System.out.println("\nQuantidade: " + lista.contarNos());

        lista.inserirMeio(new Produto("Feijão", 12));

        System.out.println("\nApós inserir no meio:");
        lista.exibir();
    }
}