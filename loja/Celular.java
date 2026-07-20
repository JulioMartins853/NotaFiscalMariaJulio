package loja;

public class Celular {
    private String modelo;
    private double preco;
    private String caminhoImagem; 

    public Celular(String modelo, double preco, String caminhoImagem) {
        this.modelo = modelo;
        this.preco = preco;
        this.caminhoImagem = caminhoImagem;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPreco() {
        return preco;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

   
    @Override
    public String toString() {
        return modelo + " - R$ " + String.format("%.2f", preco);
    }
}