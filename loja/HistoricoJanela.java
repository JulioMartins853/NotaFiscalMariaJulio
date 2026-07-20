package loja;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

import javafx.stage.Stage;

public class HistoricoJanela {

    public static void exibir(ObservableList<Pedido> listaPedidos) {
        Stage stage = new Stage();
        stage.setTitle("Histórico de Pedidos Fechados");

        
        ListView<Pedido> lvPedidos = new ListView<>(listaPedidos);
        lvPedidos.setPrefWidth(250);

        
        TextArea txtDetalhes = new TextArea();
        txtDetalhes.setEditable(false);
        txtDetalhes.setPrefWidth(350);
        txtDetalhes.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");

       
        lvPedidos.getSelectionModel().selectedItemProperty().addListener((obs, antigo, pedidoSelecionado) -> {
            if (pedidoSelecionado != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("===================================\n");
                sb.append(String.format("         DETALHES DO PEDIDO #%03d\n", pedidoSelecionado.getId()));
                sb.append("===================================\n");
                sb.append("CLIENTE:   ").append(pedidoSelecionado.getNomeCliente()).append("\n");
                sb.append("CPF:       ").append(pedidoSelecionado.getCpfCliente()).append("\n");
                sb.append("PAGAMENTO: ").append(pedidoSelecionado.getFormaPagamento()).append("\n");
                sb.append("-----------------------------------\n");
                sb.append("ITENS COMPRADOS:\n");
                
                for (Celular c : pedidoSelecionado.getItens()) {
                    sb.append(String.format(" -> %-18s R$ %8.2f\n", c.getModelo(), c.getPreco()));
                }
                
                sb.append("-----------------------------------\n");
                sb.append(String.format("TOTAL PAGO:          R$ %8.2f\n", pedidoSelecionado.getTotalPago()));
                sb.append("===================================");
                txtDetalhes.setText(sb.toString());
            } else {
                txtDetalhes.clear();
            }
        });

        HBox layoutPrincipal = new HBox(15);
        layoutPrincipal.setPadding(new Insets(15));
        layoutPrincipal.setStyle("-fx-background-color: #1e272e;");
        layoutPrincipal.getChildren().addAll(lvPedidos, txtDetalhes);

        Scene scene = new Scene(layoutPrincipal, 630, 400);
        stage.setScene(scene);
        stage.show();
    }
}