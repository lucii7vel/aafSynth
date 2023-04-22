package aliensarray.fo.aaf.editor.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import java.io.IOException;
import java.util.ResourceBundle;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ApplicationExtension.class)
class CopyControlsPaneControllerTest{

    private static final String COPY_BUTTON_TEXT_RES = "ui.controls.button.copy";
    private static final String PASTE_BUTTON_TEXT_RES = "ui.controls.button.paste";

    private CopyControlsPaneController<Integer> controller;

    @Start
    private void start(Stage stage) throws IOException{

        FXMLLoader fxml = new FXMLLoader(
                this.getClass().getResource("/fxml/copy_controls_pane.fxml"),
                ResourceBundle.getBundle("strings")
        );
        Parent root = fxml.load();
        this.controller = fxml.getController();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @Test
    void setSourceTest(FxRobot robot){

        AtomicReference<Integer> pasteContainer = new AtomicReference<>();

        controller.setCopySource(() -> 12);
        controller.setOnPaste(pasteContainer::set);

        assertNull(pasteContainer.get());
        robot.clickOn("#copyButton");
        robot.clickOn("#pasteButton");
        assertEquals(12, pasteContainer.get());

    }

    @Test
    void resourceLocalTextTest(FxRobot robot){

        ResourceBundle strings = ResourceBundle.getBundle("strings");

        Assertions.assertThat(robot.lookup("#copyButton").queryAs(Button.class)).hasText(strings.getString(COPY_BUTTON_TEXT_RES));
        Assertions.assertThat(robot.lookup("#pasteButton").queryAs(Button.class)).hasText(strings.getString(PASTE_BUTTON_TEXT_RES));

    }

    //requires test_image.png in resources
    @Test
    void previewFactoryTest(FxRobot robot){

        final Image testImage = new Image("/test_image.png");

        final AtomicInteger callCounter = new AtomicInteger(0);
        controller.setCopySource(() -> 1); //set something to call preview factory
        controller.setPreviewFactory(i -> {
            callCounter.incrementAndGet();
            return testImage;
        });
        robot.clickOn("#copyButton");
        assertEquals(1, callCounter.get());

        Assertions.assertThat(robot.lookup("#copyPreview").queryAs(ImageView.class).getImage()).isEqualTo(testImage);

    }

}