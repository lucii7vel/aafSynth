package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.ImageResampler;
import aliensarray.fo.aaf.editor.control.PointTranslator;
import aliensarray.fo.aaf.editor.controller.model.PixelDrawTarget;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class EditImageAreaController{

    private static final int DEFAULT_IMAGE_SCALE = 50;

    private static final int MAX_IMAGE_SCALE = 100;
    private static final int MIN_IMAGE_SCALE = 25;

    @FXML private ScrollPane editAreaScrollPane;
    @FXML private VBox editAreaVBox;
    @FXML private HBox editAreaHBox;
    @FXML private ImageView imageView;

    private final DoubleProperty editAreaScaleProperty;
    private final ObjectProperty<WritableImage> editImageOriginal;
    private PointTranslator xTranslator;
    private PointTranslator yTranslator;
    private final ObjectProperty<Color> primaryColorProperty;
    private final ObjectProperty<Color> secondaryColorProperty;

    public interface DrawHandler{
        void handle(Set<PixelDrawTarget> drawTargets);
    }
    private DrawHandler drawHandler;

    private Set<PixelDrawTarget> drawTargets;

    private boolean isMouseInsideEditArea = false;

    public EditImageAreaController(){
        editAreaScaleProperty = new SimpleDoubleProperty(DEFAULT_IMAGE_SCALE);
        editImageOriginal = new SimpleObjectProperty<>();
        primaryColorProperty = new SimpleObjectProperty<>();
        secondaryColorProperty = new SimpleObjectProperty<>();
        drawTargets = new HashSet<>();
    }

    @FXML
    private void initialize(){

        editAreaScrollPane.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            editAreaVBox.setMinSize(newVal.getWidth(), newVal.getHeight());
        });

        editAreaVBox.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null) editAreaHBox.setPrefSize(newVal.getWidth(), newVal.getHeight());
        });

        editAreaHBox.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null) editAreaVBox.setPrefSize(newVal.getWidth(), newVal.getHeight());
        });

        editAreaVBox.setOnScroll(scrollEvent -> {
            if(scrollEvent.isControlDown()){
                scrollEvent.consume();
                editAreaScaleProperty.setValue(editAreaScaleProperty.get() + (scrollEvent.getDeltaY()/scrollEvent.getMultiplierY())*5d);
                if(editAreaScaleProperty.get() > 0d)
                    imageView.setImage(ImageResampler.resample(editImageOriginal.get(), (float)editAreaScaleProperty.get()));
            }
        });

        editAreaScaleProperty.addListener((obs, oldVal, newVal) -> {
            if(newVal.intValue() < MIN_IMAGE_SCALE) editAreaScaleProperty.setValue(MIN_IMAGE_SCALE);
            else if(newVal.intValue() > MAX_IMAGE_SCALE) editAreaScaleProperty.setValue(MAX_IMAGE_SCALE);
        });

        imageView.imageProperty().addListener((obs, oldVal, newVal) ->
            Optional.ofNullable(editImageOriginal.get())
                    .ifPresent(origin -> {
                        xTranslator = new PointTranslator((int)newVal.getWidth(), (int)origin.getWidth());
                        yTranslator = new PointTranslator((int)newVal.getHeight(), (int)origin.getHeight());
                    })
        );

        editImageOriginal.addListener((obs, oldVal, newVal) -> {
            if(newVal != null){
                imageView.setImage(ImageResampler.resample(newVal, (float)editAreaScaleProperty.get()));
            }else imageView.setImage(null);
        });

        imageView.setOnMousePressed(e -> {
            PixelDrawTarget drawTarget = this.getDrawTarget(e);
            drawTargets.add(drawTarget);
            this.draw(drawTarget);
        });

        imageView.setOnMouseDragged(e -> {
            if(!isMouseInsideEditArea) return;
            PixelDrawTarget drawTarget = this.getDrawTarget(e);
            if(!drawTargets.contains(drawTarget)){
                drawTargets.add(drawTarget);
                this.draw(drawTarget);
            }
        });

        imageView.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> isMouseInsideEditArea = true);
        imageView.addEventFilter(MouseEvent.MOUSE_EXITED, e -> isMouseInsideEditArea = false);

        imageView.setOnMouseReleased(e -> {
            Optional.ofNullable(drawHandler).ifPresent(handler -> handler.handle(drawTargets));
            drawTargets.clear();
        });

    }

    private PixelDrawTarget getDrawTarget(MouseEvent event){

        final int x = xTranslator.trans((int)event.getX());
        final int y = yTranslator.trans((int)event.getY());

        final Color color = event.getButton().equals(MouseButton.PRIMARY) ? primaryColorProperty().get()
                : secondaryColorProperty().get();

        return new PixelDrawTarget(x, y, color);

    }

    private void draw(PixelDrawTarget target){
        this.draw(target.x(), target.y(), target.color());
    }

    public void draw(int x, int  y, Color color){
        editImageOriginal.get().getPixelWriter().setColor(x, y, color);
        imageView.setImage(ImageResampler.resample(editImageOriginal.get(), (float)editAreaScaleProperty.get()));
    }

    public ObjectProperty<Color> primaryColorProperty(){
        return this.primaryColorProperty;
    }

    public ObjectProperty<Color> secondaryColorProperty(){
        return this.secondaryColorProperty;
    }

    public void setDrawHandler(DrawHandler drawHandler){
        this.drawHandler = drawHandler;
    }

    public void setImage(WritableImage image){
        this.editImageOriginal.set(image);
    }

}
