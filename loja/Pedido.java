package loja;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Pedido {
    private static int contador = 1;
    private int id;
    private String nomeCliente;
    private String cpfCliente;
    private String formaPagamento;
    private double totalPago;
    private ObservableList<Celular> itens;

    public Pedido(String nomeCliente, String cpfCliente, String formaPagamento, double totalPago, ObservableList<Celular> itensCarrinho) {
        this.id = contador++;
        this.nomeCliente = nomeCliente;
        this.cpfCliente = cpfCliente;
        this.formaPagamento = formaPagamento;
        this.totalPago = totalPago;
        this.itens = FXCollections.observableArrayList(itensCarrinho);
    }

    public int getId() { return id; }
    public String getNomeCliente() { return nomeCliente; }
    public String getCpfCliente() { return cpfCliente; }
    public String getFormaPagamento() { return formaPagamento; }
    public double getTotalPago() { return totalPago; }
    public ObservableList<Celular> getItens() { return itens; }

    @Override
    public String toString() {
        return String.format("Pedido #%03d - %s (R$ %.2f)", id, nomeCliente, totalPago);
    }
}