package loja;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        LojaController controller = new LojaController();

   
        Scene scene = new Scene(controller.getView(), 800, 600);
        
        stage.setScene(scene);
        stage.setTitle("Maria & Julio - Loja de Celulares");

        try{
            Image logo = new Image(getClass().getResourceAsStream("/loja/imagens/logo.png"));
            stage.getIcons().add(logo);
        } catch (Exception e){
            System.out.println("Não foi possível carregar a imagem da logo: " + e.getMessage());
        }
        
        stage.show();
    }
}