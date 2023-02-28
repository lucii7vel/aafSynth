package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.AppPrefs;
import aliensarray.fo.aaf.editor.app.ImageResampler;
import aliensarray.fo.aaf.editor.control.PointTranslator;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.Optional;

public class EditImageAreaController{

    private static final int DEFAULT_IMAGE_SCALE = 50;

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
    public interface ClickHandler{
        void handle(int x, int y, Color color);
    }
    private ClickHandler onClickHandler;

    public EditImageAreaController(){
        editAreaScaleProperty = new SimpleDoubleProperty(DEFAULT_IMAGE_SCALE);
        editImageOriginal = new SimpleObjectProperty<>();
        primaryColorProperty = new SimpleObjectProperty<>();
        secondaryColorProperty = new SimpleObjectProperty<>();
    }

    @FXML
    private void initialize(){

        editAreaScrollPane.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            editAreaVBox.setMinSize(newVal.getWidth(), newVal.getHeight());
        });

        editAreaScrollPane.getStylesheets().add(AppPrefs.getTheme().getStyleCss());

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

        imageView.imageProperty().addListener((obs, oldVal, newVal) ->
            Optional.ofNullable(editImageOriginal.get())
                    .ifPresent(origin -> {
                        xTranslator = new PointTranslator((int)newVal.getWidth(), (int)origin.getWidth());
                        yTranslator = new PointTranslator((int)newVal.getHeight(), (int)origin.getHeight());
                    })
        );

        editImageOriginal.addListener((obs, oldVal, newVal) -> {
            if(newVal != null){
                imageView.setImage(ImageResampler.resample(newVal, DEFAULT_IMAGE_SCALE));
            }
        });

        imageView.setOnMouseClicked(e -> {
            if(!e.getButton().equals(MouseButton.PRIMARY) && !e.getButton().equals(MouseButton.SECONDARY))
                return;
            Color drawColor = e.getButton().equals(MouseButton.PRIMARY) ? primaryColorProperty().get()
                    : secondaryColorProperty().get();

            int x = xTranslator.trans((int)e.getX());
            int y = yTranslator.trans((int)e.getY());

            editImageOriginal.get().getPixelWriter().setColor(x, y, drawColor);
            imageView.setImage(ImageResampler.resample(editImageOriginal.get(), (float)editAreaScaleProperty.get()));

            Optional.ofNullable(onClickHandler).ifPresent(handler -> handler.handle(x, y, drawColor));

        });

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

    public void setOnClickHandler(ClickHandler onClickHandler){
        this.onClickHandler = onClickHandler;
    }

    public void setImage(WritableImage image){
        this.editImageOriginal.set(image);
    }

}
