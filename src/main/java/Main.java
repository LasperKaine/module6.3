package view;

import controller.PetController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Pet;

/**
 * View: JavaFX Application showing a canvas with the pet image.
 */
public class PetView extends Application {
    private static final int CANVAS_WIDTH = 500;
    private static final int CANVAS_HEIGHT = 400;

    private Canvas canvas;
    private GraphicsContext gc;
    private Image petImage;

    private PetController controller;

    @Override
    public void start(Stage primaryStage) {
        // Create model and controller
        Pet pet = new Pet(CANVAS_WIDTH / 2.0, CANVAS_HEIGHT / 2.0);
        // create view UI components
        canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        gc = canvas.getGraphicsContext2D();

        // load image from resources (put pet.png in src/main/resources)
        try {
            petImage = new Image(getClass().getResourceAsStream("/pet.png"));
        } catch (Exception e) {
            petImage = null;
            System.err.println("pet.png not found in resources. Place an image at src/main/resources/pet.png");
        }

        // Create controller
        controller = new PetController(pet, this);

        // Mouse moved: set new target (pet moves while mouse is inside)
        canvas.addEventHandler(MouseEvent.MOUSE_MOVED, e -> {
            controller.movePetTo(e.getX(), e.getY());
        });

        // Mouse exited: stop moving
        canvas.addEventHandler(MouseEvent.MOUSE_EXITED, e -> controller.stopMoving());

        // Optional: clicking the canvas teleports the pet to that location
        canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            pet.setPosition(e.getX(), e.getY());
            draw();
        });

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, CANVAS_WIDTH, CANVAS_HEIGHT);

        primaryStage.setTitle("Virtual Pet");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Initial draw
        draw();
    }

    /**
     * Called on JavaFX thread to redraw the pet at current pet location.
     * This method is safe to call directly from Platform.runLater().
     */
    public void draw() {
        gc.clearRect(0, 0, CANVAS_WIDTH, CANVAS_HEIGHT);
        double petX = controller.getPetX();
        double petY = controller.getPetY();

        if (petImage != null) {
            double drawX = petX - petImage.getWidth() / 2.0;
            double drawY = petY - petImage.getHeight() / 2.0;
            gc.drawImage(petImage, drawX, drawY);
        } else {
            // fallback: small circle if image missing
            gc.fillOval(petX - 12, petY - 12, 24, 24);
        }
    }
}