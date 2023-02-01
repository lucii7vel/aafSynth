package aliensarray.fo.aaf.editor;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class AafEditor extends Application{

    private static final int DEFAULT_STAGE_WIDTH = 800;
    private static final int DEFAULT_STAGE_HEIGHT = 600;

    @Override
    public void start(Stage primaryStage) throws Exception{

        try{

            ResourceBundle strings = ResourceBundle.getBundle("strings");

            Optional<URL> fxml =  Optional.ofNullable(AafEditor.class.getResource("/fxml/primary.fxml"));
            if(fxml.isEmpty()) throw new FileNotFoundException();

            Parent root = FXMLLoader.load(fxml.get(), strings);

            Scene scene = new Scene(root, DEFAULT_STAGE_WIDTH, DEFAULT_STAGE_HEIGHT);
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.show();

        }catch(IOException e){
            e.printStackTrace();
        }

    }

}
