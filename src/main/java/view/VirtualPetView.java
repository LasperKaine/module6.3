package view;

import controller.PetController;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class VirtualPetView extends Application {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;

    private Canvas canvas;
    private GraphicsContext gc;
    private PetController controller;
    private Image petImage;

    @Override
    public void init() {
        controller = new PetController(this);
        petImage = new Image(getClass().getResource("/pet.png").toExternalForm());
    }

    @Override
    public void start(Stage primaryStage) {
        canvas = new Canvas(WIDTH, HEIGHT);
        gc = canvas.getGraphicsContext2D();

        // Hiiren liikkeet
        canvas.setOnMouseMoved(event -> controller.setTarget(event.getX(), event.getY()));
        canvas.setOnMouseExited(event -> controller.stopPet());

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        primaryStage.setTitle("Virtual Pet");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Animaation looppi
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                controller.update();
            }
        };
        timer.start();
    }

    public void updateCanvas(double petX, double petY) {
        gc.clearRect(0, 0, WIDTH, HEIGHT);
        gc.drawImage(petImage, petX - petImage.getWidth()/2, petY - petImage.getHeight()/2);
    }

    public static void main(String[] args) {
        launch(args);
    }
}