package modelo;

public class Produto {
    private String nome;
    private double preco;
    private int id;
    private static int contador = 1;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.id = contador++;
    }

    public int getId() { return id; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return "Produto{" + nome + ", preco=" + preco + ", id=" + id + "}";
    }
}