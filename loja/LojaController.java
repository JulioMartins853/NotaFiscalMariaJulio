package loja;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LojaController {

    private VBox rootContainer;

    // --- TELA DE LOGIN ---
    private VBox painelLogin;
    private TextField txtUsuario;
    private PasswordField txtSenha;
    private Button btnEntrar;

    // --- TELA DA LOJA ---
    private TabPane tabPane;
    private Tab tabCatalogo;
    private Tab tabPagamento;
    private Tab tabNotaFiscal;

    // Componentes da Aba 1 
    private ListView<Celular> lvProdutos;
    private ImageView imgVisualizacao;
    private Button btnAddCarrinho;          
    private ListView<Celular> lvCarrinho;   
    private Label lblTotalCarrinho;         
    private Button btnIrParaPagamento;
    private Button btnRemoverCarrinho;
    private Button btnVerHistorico;

    // Listas na memória
    private ObservableList<Celular> listaCarrinho; 
    private ObservableList<Pedido> historicoPedidos; 

    // Pagamento e Dados
    private ComboBox<String> cbPagamento;
    private ComboBox<Integer> cbParcelas;       
    private Label lblParcelas;                  
    private TextField txtChavePix;              
    private Label lblChavePix;                  
    private TextField txtTelefone;
    private TextField txtEndereco;
    private TextField txtCpf;   
    private TextField txtNome;  
    private Button btnFinalizarCompra;
    private Button bntVoltar; 
    private Label lblResumo;

    // Nota Fiscal
    private TextArea txtNotaFiscal;
    private Button btnNovaCompra;

    public LojaController() {
        initComponents();
    }

    private void initComponents() {
        rootContainer = new VBox();
        rootContainer.setStyle("-fx-background-color: #f8f9fa;");

        listaCarrinho = FXCollections.observableArrayList();
        historicoPedidos = FXCollections.observableArrayList(); 

        construirTelaLogin();
        construirTelaLoja();

        rootContainer.getChildren().add(painelLogin);
        initListeners();
    }

    private void construirTelaLogin() {
        painelLogin = new VBox(15);
        painelLogin.setAlignment(Pos.CENTER);
        painelLogin.setPadding(new Insets(50));
        painelLogin.setStyle("-fx-background-color: #1e272e;");
        painelLogin.setPrefHeight(800);

        Label lblTitulo = new Label("MJ Celulares");
        lblTitulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label lblSubtitulo = new Label("Insira suas credenciais para acessar o sistema");
        lblSubtitulo.setStyle("-fx-font-size: 12px; -fx-text-fill: #ffffff;");

        txtUsuario = new TextField();
        txtUsuario.setPromptText("Nome de usuário");
        txtUsuario.setMaxWidth(300);
        txtUsuario.setStyle("-fx-padding: 10px; -fx-font-size: 13px;");

        txtSenha = new PasswordField();
        txtSenha.setPromptText("Sua senha");
        txtSenha.setMaxWidth(300);
        txtSenha.setStyle("-fx-padding: 10px; -fx-font-size: 13px;");

        btnEntrar = new Button("Entrar");
        btnEntrar.setMinWidth(300);
        btnEntrar.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 5px;");

        painelLogin.getChildren().addAll(lblTitulo, lblSubtitulo, txtUsuario, txtSenha, btnEntrar);
    }

    private void construirTelaLoja() {
        tabPane = new TabPane();
        tabPane.setStyle("-fx-background-color: #2c3e50;");
        VBox.setVgrow(tabPane, javafx.scene.layout.Priority.ALWAYS);

        tabCatalogo = new Tab("1. Selecionar Celulares");
        tabPagamento = new Tab("2. Pagamento");
        tabNotaFiscal = new Tab("3. Nota Fiscal");

        tabCatalogo.setClosable(false);
        tabPagamento.setClosable(false);
        tabNotaFiscal.setClosable(false);

        tabPagamento.setDisable(true);
        tabNotaFiscal.setDisable(true);

    
        // ABA DOS APARELHOS
        
        VBox painelCatalogo = new VBox(15);
        painelCatalogo.setPadding(new Insets(20));
        painelCatalogo.setStyle("-fx-background-color: #1e272e;");
        painelCatalogo.setAlignment(Pos.CENTER);
        
        Label lblProdutos = new Label("Produtos Disponíveis:");
        lblProdutos.setStyle("-fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #ffffff;");
        lblProdutos.setMaxWidth(650);

        ObservableList<Celular> celulares = FXCollections.observableArrayList(
            new Celular("iPhone 15 Pro", 7500.00, "imagens/iphone.png"),
            new Celular("Samsung Galaxy S24 Ultra", 6800.00, "imagens/samsung.png"),
            new Celular("Xiaomi 14 Ultra", 5500.00, "imagens/xiaomi.png"),
            new Celular("Motorola Edge 50", 4200.00, "imagens/motorola.png"),
            new Celular("Galaxy A56 5G", 2200.00, "imagens/A56.png"),
            new Celular("Galaxy A36 5G", 1600.00, "imagens/A36.png"),
            new Celular("Iphone 14 256gb", 3600.00, "imagens/iphone14.png")
        );
        lvProdutos = new ListView<>(celulares);
        lvProdutos.setPrefHeight(130);
        lvProdutos.setMaxWidth(500);
        lvProdutos.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        imgVisualizacao = new ImageView();
        imgVisualizacao.setFitHeight(110);
        imgVisualizacao.setFitWidth(110);
        imgVisualizacao.setPreserveRatio(true);

        btnAddCarrinho = new Button("➕ Adicionar ao Carrinho");
        btnAddCarrinho.setDisable(true);
        btnAddCarrinho.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5px;");

        VBox layoutFotoBotao = new VBox(10);
        layoutFotoBotao.setAlignment(Pos.CENTER);
        layoutFotoBotao.getChildren().addAll(imgVisualizacao, btnAddCarrinho);

        HBox layoutSelecao = new HBox(15);
        layoutSelecao.setAlignment(Pos.CENTER);
        layoutSelecao.setMaxWidth(650);
        layoutSelecao.getChildren().addAll(lvProdutos, layoutFotoBotao);

        // PARTE INFERIOR: CARRINHO DE COMPRAS 
        Label lblCarrinho = new Label("Seu Carrinho de Compras:");
        lblCarrinho.setStyle("-fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #ffffff;");
        lblCarrinho.setMaxWidth(650);

        lvCarrinho = new ListView<>(listaCarrinho); 
        lvCarrinho.setPrefHeight(100); 
        lvCarrinho.setMaxWidth(650);
        lvCarrinho.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        lblTotalCarrinho = new Label("Total Acumulado: R$ 0,00");
        lblTotalCarrinho.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #c0392b;");

        btnRemoverCarrinho = new Button("❌ Remover do Carrinho");
        btnRemoverCarrinho.setDisable(true); 
        btnRemoverCarrinho.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5px;");

        btnIrParaPagamento = new Button("Avançar para Pagamento →");
        btnIrParaPagamento.setDisable(true);
        btnIrParaPagamento.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8px 15px; -fx-background-radius: 5px;");

        btnVerHistorico = new Button("📊 Histórico"); // <-- Inicializado
        btnVerHistorico.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8px 15px; -fx-background-radius: 5px; -fx-border-color: #ffffff; -fx-border-radius: 5px;");

        HBox layoutAcoesCarrinho = new HBox(20);
        layoutAcoesCarrinho.setAlignment(Pos.CENTER);
        layoutAcoesCarrinho.setMaxWidth(650);
        layoutAcoesCarrinho.getChildren().addAll(lblTotalCarrinho, btnRemoverCarrinho, btnIrParaPagamento, btnVerHistorico);

        painelCatalogo.getChildren().addAll(lblProdutos, layoutSelecao, lblCarrinho, lvCarrinho, layoutAcoesCarrinho);
        tabCatalogo.setContent(painelCatalogo);


       
        // PAGAMENTO 
   
        VBox painelPagamento = new VBox(12); 
        painelPagamento.setPadding(new Insets(20));
        painelPagamento.setStyle("-fx-background-color: #1e272e;"); 
        painelPagamento.setAlignment(Pos.CENTER);

        lblResumo = new Label("Resumo do Pedido: ");
        lblResumo.setStyle("-fx-font-size: 14px; -fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblResumo.setMaxWidth(400);

        Label lblNome = new Label("Nome do Cliente");
        lblNome.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblNome.setMaxWidth(400);
        txtNome = new TextField();
        txtNome.setPromptText("Maria do Carmo Pereira");
        txtNome.setMaxWidth(400);

        Label lblCpf = new Label("CPF do cliente:");
        lblCpf.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblCpf.setMaxWidth(400);
        txtCpf = new TextField();
        txtCpf.setPromptText("xxx.xxx.xxx-xx");
        txtCpf.setMaxWidth(400);

        Label lblTelefone = new Label("Telefone de Contato:");
        lblTelefone.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblTelefone.setMaxWidth(400);
        txtTelefone = new TextField();
        txtTelefone.setPromptText("(00) 99999-9999");
        txtTelefone.setMaxWidth(400);

        Label lblEndereco = new Label("Endereço de Entrega:");
        lblEndereco.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblEndereco.setMaxWidth(400);
        txtEndereco = new TextField();
        txtEndereco.setPromptText("Rua, Número, Bairro - Cidade/UF");
        txtEndereco.setMaxWidth(400);

        Label lblForma = new Label("Escolha a Forma de Pagamento:");
        lblForma.setStyle("-fx-font-weight: bold; -fx-text-fill: #ffffff;");
        lblForma.setMaxWidth(400);

        ObservableList<String> formas = FXCollections.observableArrayList(
            "Pix (10% de Desconto)", "Cartão de Crédito", "Cartão de Débito", "Boleto Bancário"
        );
        cbPagamento = new ComboBox<>(formas);
        cbPagamento.setPromptText("Selecione...");
        cbPagamento.setMaxWidth(400);

        lblParcelas = new Label("Selecione a quantidade de parcelas:");
        lblParcelas.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblParcelas.setMaxWidth(400);
        ObservableList<Integer> opcoesParcelas = FXCollections.observableArrayList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        cbParcelas = new ComboBox<>(opcoesParcelas);
        cbParcelas.setPromptText("Parcelas...");
        cbParcelas.setMaxWidth(400);

        lblParcelas.setVisible(false);
        lblParcelas.setManaged(false);
        cbParcelas.setVisible(false);
        cbParcelas.setManaged(false);

        lblChavePix = new Label("Chave Pix da Loja (CNPJ):");
        lblChavePix.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        lblChavePix.setMaxWidth(400);
        txtChavePix = new TextField("12.345.678/0001-99");
        txtChavePix.setEditable(false);
        txtChavePix.setMaxWidth(400);
        txtChavePix.setStyle("-fx-font-weight: bold; -fx-text-fill: #07a94b; -fx-background-color: #ffffff;");

        lblChavePix.setVisible(false);
        lblChavePix.setManaged(false);
        txtChavePix.setVisible(false);
        txtChavePix.setManaged(false);
        
        btnFinalizarCompra = new Button("✔ Finalizar Compra e Emitir Nota");
        btnFinalizarCompra.setStyle("-fx-background-color: #07a94b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 5px;");
        
        bntVoltar = new Button("← Voltar");
        bntVoltar.setStyle("-fx-background-color: #07a94b; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 5px;");

        HBox layoutBotoes = new HBox(15);
        layoutBotoes.setAlignment(Pos.CENTER); 
        layoutBotoes.setMaxWidth(400);
        layoutBotoes.getChildren().addAll(bntVoltar, btnFinalizarCompra);

        painelPagamento.getChildren().addAll(
            lblResumo, 
            lblNome, txtNome,
            lblCpf, txtCpf,
            lblTelefone, txtTelefone, 
            lblEndereco, txtEndereco, 
            lblForma, cbPagamento, 
            lblParcelas, cbParcelas,
            lblChavePix, txtChavePix,
            layoutBotoes
        );
        tabPagamento.setContent(painelPagamento);


        //NOTA FISCAL 
        
        VBox painelNota = new VBox(15);
        painelNota.setPadding(new Insets(20));
        painelNota.setStyle("-fx-background-color: #1e272e;");
        
        
        painelNota.setAlignment(Pos.CENTER); 

        Label lblNotaTitulo = new Label("Cupom Fiscal Emitido com Sucesso:");
        lblNotaTitulo.setStyle("-fx-font-weight: bold; -fx-text-fill: #27ae60; -fx-font-size: 14px;");
        
        
        lblNotaTitulo.setMaxWidth(450); 
        lblNotaTitulo.setAlignment(Pos.CENTER);

        txtNotaFiscal = new TextArea();
        txtNotaFiscal.setEditable(false);
        
      
        txtNotaFiscal.setMaxWidth(450);  
        txtNotaFiscal.setPrefWidth(450); 
        
        
        txtNotaFiscal.setMaxHeight(Double.MAX_VALUE); 
        txtNotaFiscal.setPrefHeight(400); 
       
        txtNotaFiscal.setStyle(
            "-fx-font-family: 'Courier New'; " +
            "-fx-font-size: 12px; " +
            "-fx-control-inner-background: #fffdf0; " +
            "-fx-border-color: #e0d0b0;"
        );

       
        VBox.setVgrow(txtNotaFiscal, javafx.scene.layout.Priority.ALWAYS);

        btnNovaCompra = new Button("Menu Inicial");
        btnNovaCompra.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8px 15px; -fx-background-radius: 5px;");
        btnNovaCompra.setMaxWidth(450); // Faz o botão ficar alinhado no mesmo bloco

        painelNota.getChildren().addAll(lblNotaTitulo, txtNotaFiscal, btnNovaCompra);
        tabNotaFiscal.setContent(painelNota);

        tabPane.getTabs().addAll(tabCatalogo, tabPagamento, tabNotaFiscal);
    }

    private void initListeners() {
        
        btnEntrar.setOnAction(evt -> {
            String usuario = txtUsuario.getText().trim();
            String senha = txtSenha.getText();

            if (!usuario.isEmpty() && !senha.isEmpty()) {
                rootContainer.getChildren().clear();
                rootContainer.getChildren().add(tabPane);
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Por favor, preencha o usuário e a senha!");
                alert.setTitle("Campos Incompletos");
                alert.setHeaderText(null);
                alert.showAndWait();
            }
        });

        lvProdutos.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, celularSelecionado) -> {
            if (celularSelecionado != null) {
                try {
                    Image img = new Image(getClass().getResourceAsStream(celularSelecionado.getCaminhoImagem()));
                    imgVisualizacao.setImage(img);
                } catch (Exception e) {
                    imgVisualizacao.setImage(null);
                }
                btnAddCarrinho.setDisable(false);
            }
        });

        btnAddCarrinho.setOnAction(evt -> {
            Celular selecionado = lvProdutos.getSelectionModel().getSelectedItem();
            if (selecionado != null) {
                listaCarrinho.add(selecionado); 
                double totalParcial = calcularTotalCarrinho();
                lblTotalCarrinho.setText("Total Acumulado: R$ " + String.format("%.2f", totalParcial));
                btnIrParaPagamento.setDisable(false); 
            }
        });

        lvCarrinho.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selecionadoNoCarrinho) -> {
            if (selecionadoNoCarrinho != null) {
                btnRemoverCarrinho.setDisable(false);
            } else {
                btnRemoverCarrinho.setDisable(true);
            }
        });

        btnRemoverCarrinho.setOnAction(evt -> {
            Celular itemSelecionado = lvCarrinho.getSelectionModel().getSelectedItem();
            if (itemSelecionado != null) {
                listaCarrinho.remove(itemSelecionado); 
                double totalParcial = calcularTotalCarrinho();
                lblTotalCarrinho.setText("Total Acumulado: R$ " + String.format("%.2f", totalParcial));
                if (listaCarrinho.isEmpty()) {
                    btnIrParaPagamento.setDisable(true);
                }
                lvCarrinho.getSelectionModel().clearSelection(); 
            }
        });

        lvCarrinho.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { 
                Celular itemSelecionado = lvCarrinho.getSelectionModel().getSelectedItem();
                if (itemSelecionado != null) {
                    listaCarrinho.remove(itemSelecionado);
                    double totalParcial = calcularTotalCarrinho();
                    lblTotalCarrinho.setText("Total Acumulado: R$ " + String.format("%.2f", totalParcial));
                    if (listaCarrinho.isEmpty()) {
                        btnIrParaPagamento.setDisable(true);
                    }
                }
            }
        });

        cbPagamento.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, novaForma) -> {
            lblParcelas.setVisible(false);
            lblParcelas.setManaged(false);
            cbParcelas.setVisible(false);
            cbParcelas.setManaged(false);
            lblChavePix.setVisible(false);
            lblChavePix.setManaged(false);
            txtChavePix.setVisible(false);
            txtChavePix.setManaged(false);

            if (novaForma != null) {
                if (novaForma.contains("Crédito")) {
                    lblParcelas.setVisible(true);
                    lblParcelas.setManaged(true);
                    cbParcelas.setVisible(true);
                    cbParcelas.setManaged(true);
                } else if (novaForma.contains("Pix")) {
                    lblChavePix.setVisible(true);
                    lblChavePix.setManaged(true);
                    txtChavePix.setVisible(true);
                    txtChavePix.setManaged(true);
                }
            }
        });

        btnIrParaPagamento.setOnAction(evt -> {
            double total = calcularTotalCarrinho();
            lblResumo.setText("Itens no Pedido: " + listaCarrinho.size() + " aparelho(s) | Total: R$ " + String.format("%.2f", total));
            tabPagamento.setDisable(false);
            tabPane.getSelectionModel().select(tabPagamento);
            tabCatalogo.setDisable(true);
        });

        bntVoltar.setOnAction(evt -> {
            tabCatalogo.setDisable(false);                  
            tabPane.getSelectionModel().select(tabCatalogo);    
            tabPagamento.setDisable(true);                  
        });

        
        btnVerHistorico.setOnAction(evt -> {
            abrirJanelaHistorico();
        });

        btnFinalizarCompra.setOnAction(evt -> {
            String formaPagto = cbPagamento.getValue();
            String nome = txtNome.getText().trim();
            String cpf = txtCpf.getText().trim();
            String telefone = txtTelefone.getText().trim();
            String endereco = txtEndereco.getText().trim();

            if (nome.isEmpty() || cpf.isEmpty() || telefone.isEmpty() || endereco.isEmpty() || formaPagto == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Atenção: Todos os campos devem ser preenchidos!");
                alert.showAndWait();
                return;
            }

            if (formaPagto.contains("Crédito") && cbParcelas.getValue() == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Atenção: Selecione a quantidade de parcelas para o Cartão de Crédito!");
                alert.showAndWait();
                return;
            }

          
            double subtotal = calcularTotalCarrinho();
            double totalReal = formaPagto.contains("Pix") ? subtotal * 0.90 : subtotal;
            Pedido novoPedido = new Pedido(nome, cpf, formaPagto, totalReal, listaCarrinho);
            historicoPedidos.add(novoPedido);

            gerarNotaFiscalCompleta(nome, cpf, telefone, endereco, formaPagto);

            tabNotaFiscal.setDisable(false);
            tabPane.getSelectionModel().select(tabNotaFiscal);
            tabPagamento.setDisable(true);
        });

        btnNovaCompra.setOnAction(evt -> {
            lvProdutos.getSelectionModel().clearSelection();
            imgVisualizacao.setImage(null);
            listaCarrinho.clear(); 
            cbPagamento.setValue(null);
            cbParcelas.setValue(null);
            
            lblParcelas.setVisible(false);
            lblParcelas.setManaged(false);
            cbParcelas.setVisible(false);
            cbParcelas.setManaged(false);
            lblChavePix.setVisible(false);
            lblChavePix.setManaged(false);
            txtChavePix.setVisible(false);
            txtChavePix.setManaged(false);

            txtNome.clear();
            txtCpf.clear();
            txtTelefone.clear();
            txtEndereco.clear();
            txtNotaFiscal.clear();
            lblTotalCarrinho.setText("Total Acumulado: R$ 0,00");
            btnAddCarrinho.setDisable(true);
            btnIrParaPagamento.setDisable(true);
            btnRemoverCarrinho.setDisable(true);

            tabCatalogo.setDisable(false);
            tabPane.getSelectionModel().select(tabCatalogo);
            tabPagamento.setDisable(true);
            tabNotaFiscal.setDisable(true);
        });
    }

    private double calcularTotalCarrinho() {
        double soma = 0;
        for (Celular c : listaCarrinho) {
            soma += c.getPreco();
        }
        return soma;
    }

    
    private void abrirJanelaHistorico() {
        Stage stage = new Stage();
        stage.setTitle("Histórico de Pedidos Fechados");

        ListView<Pedido> lvPedidos = new ListView<>(historicoPedidos);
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

    private void gerarNotaFiscalCompleta(String nome, String cpf, String telefone, String endereco, String pagamento) {
        double subtotal = calcularTotalCarrinho();
        double totalComDesconto = subtotal;

        if (pagamento.contains("Pix")) {
            totalComDesconto = subtotal * 0.90; 
        }

        StringBuilder nf = new StringBuilder();
        nf.append("=========================================\n");
        nf.append("              M&J CELULARES              \n");
        nf.append("       NOTA FISCAL DE VENDA CONSUMO      \n");
        nf.append("=========================================\n");
        nf.append(" DADOS DO CLIENTE:\n");
        nf.append(String.format(" Nome:      %s\n", nome));
        nf.append(String.format(" CPF:       %s\n", cpf));
        nf.append(String.format(" FONE:      %s\n", telefone));
        nf.append(String.format(" ENDEREÇO:  %s\n", endereco));
        nf.append("-----------------------------------------\n");
        nf.append(" ITENS COMPRADOS:\n");
        
        for (Celular c : listaCarrinho) {
            nf.append(String.format(" -> %-25s R$ %8.2f\n", c.getModelo(), c.getPreco()));
        }
        
        nf.append("-----------------------------------------\n");
        nf.append(String.format(" SUB-TOTAL:                 R$ %8.2f\n", subtotal));
        
        if (pagamento.contains("Crédito")) {
            int qtdParcelas = cbParcelas.getValue();
            double valorParcela = totalComDesconto / qtdParcelas;
            nf.append(String.format(" COND. PAG: %s (%dx)\n", pagamento, qtdParcelas));
            nf.append(String.format(" PARCELADO: %dx de R$ %.2f\n", qtdParcelas, valorParcela));
        } else if (pagamento.contains("Pix")) {
            nf.append(String.format(" COND. PAG: %s\n", pagamento));
            nf.append(String.format(" CHAVE PIX: %s\n", txtChavePix.getText()));
        } else {
            nf.append(String.format(" COND. PAG: %s\n", pagamento));
        }
        
        nf.append(String.format(" TOTAL PAGO (C/ DESC.):     R$ %8.2f\n", totalComDesconto));
        nf.append("=========================================\n");
        nf.append("      OBRIGADO PELA PREFERÊNCIA!           \n");
        nf.append("           Atenciosamente,                  \n");
        nf.append("            MJ Celulares.                   \n");
        nf.append("=========================================");

        txtNotaFiscal.setText(nf.toString());
    }

    public VBox getView() {
        return rootContainer;
    }
}