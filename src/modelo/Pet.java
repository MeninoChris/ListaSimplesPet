package modelo;

public class Pet {
    private String nome;
    private int idade;
    private String especie;
    private int id;
    private static int contador = 1;

    public Pet(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        this.id = contador++;
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getEspecie() { return especie; }
    public int getId() { return id; }

    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setEspecie(String especie) { this.especie = especie; }

    @Override
    public String toString() {
        return "Pet{" + nome + ", idade=" + idade + ", especie=" + especie + ", id=" + id + "}";
    }
}