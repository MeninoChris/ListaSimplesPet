package lista;

import modelo.Pet;

public class ArrayPet {
    private Pet[] pets;
    private int contador;

    public ArrayPet(int tamanho) {
        pets = new Pet[tamanho];
        contador = 0;
    }

    public void inserir(Pet pet) {
        if (contador < pets.length) {
            pets[contador++] = pet;
        }
    }

    public void exibir() {
        for (int i = 0; i < contador; i++) {
            System.out.println(pets[i]);
        }
    }

    public void ordenarPorNome() {
        for (int i = 0; i < contador - 1; i++) {
            for (int j = 0; j < contador - 1 - i; j++) {
                if (pets[j].getNome().compareToIgnoreCase(pets[j + 1].getNome()) > 0) {
                    Pet temp = pets[j];
                    pets[j] = pets[j + 1];
                    pets[j + 1] = temp;
                }
            }
        }
    }

    public Pet buscaBinaria(int id, int inicio, int fim) {
        if (inicio > fim) return null;

        int meio = (inicio + fim) / 2;

        if (pets[meio].getId() == id) return pets[meio];

        if (id < pets[meio].getId())
            return buscaBinaria(id, inicio, meio - 1);
        else
            return buscaBinaria(id, meio + 1, fim);
    }

    public Pet pesquisar(int id) {
        return buscaBinaria(id, 0, contador - 1);
    }
}