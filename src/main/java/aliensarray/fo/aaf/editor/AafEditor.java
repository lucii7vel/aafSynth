package aliensarray.fo.aaf.editor;

import aliensarray.fo.aaf.editor.controller.PrimaryStageController;
import aliensarray.fo.aaf.editor.event.HotKeysEventHandler;
import aliensarray.fo.aaf.editor.event.UnsavedChangesCheckHandler;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class AafEditor extends Application{

    private static final int DEFAULT_STAGE_WIDTH = 800;
    private static final int DEFAULT_STAGE_HEIGHT = 600;
    private static final String PRIMARY_STAGE_RES = "/fxml/primary.fxml";

    @Override
    public void start(Stage primaryStage) throws Exception{

        try{

            ResourceBundle strings = ResourceBundle.getBundle("strings");

            Optional<URL> fxml =  Optional.ofNullable(AafEditor.class.getResource(PRIMARY_STAGE_RES));
            if(fxml.isEmpty()) throw new FileNotFoundException();

            FXMLLoader fxmlLoader = new FXMLLoader(fxml.get(), strings);
            Parent root = fxmlLoader.load();
            PrimaryStageController controller = fxmlLoader.getController();

            Scene scene = new Scene(root, DEFAULT_STAGE_WIDTH, DEFAULT_STAGE_HEIGHT);
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(600);
            scene.addEventFilter(KeyEvent.KEY_PRESSED, new HotKeysEventHandler());
            primaryStage.setOnCloseRequest(new UnsavedChangesCheckHandler(controller::getEditFileAccessor));
            primaryStage.show();

        }catch(IOException e){
            LoggerFactory.getLogger(AafEditor.class).error("Can't load resource {}", PRIMARY_STAGE_RES);
            e.printStackTrace();
        }

    }

}
