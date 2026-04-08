package principal;

import lista.ArrayPet;
import modelo.Pet;

public class MainPet {
    public static void main(String[] args) {
        ArrayPet lista = new ArrayPet(10);

        lista.inserir(new Pet("Thor", 3, "Cachorro"));
        lista.inserir(new Pet("Mimi", 2, "Gato"));
        lista.inserir(new Pet("Apolo", 1, "Ave"));

        System.out.println("Original:");
        lista.exibir();

        System.out.println("\nOrdenado:");
        lista.ordenarPorNome();
        lista.exibir();

        System.out.println("\nBusca ID 2:");
        System.out.println(lista.pesquisar(2));
    }
}