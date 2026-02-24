package controller;

import javafx.application.Platform;
import view.PetView;
import model.Pet;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Controller: receives input (mouse) and updates the model.
 * Runs a background thread to move the pet and requests view updates.
 */
public class PetController {
    private final Pet pet;
    private final PetView view;

    private final AtomicBoolean moving = new AtomicBoolean(false);
    private Thread workerThread;

    public PetController(Pet pet, PetView view) {
        this.pet = pet;
        this.view = view;
    }

    /**
     * New target requested (mouse moved inside canvas).
     * Starts the movement thread if necessary.
     */
    public synchronized void movePetTo(double x, double y) {
        pet.setTarget(x, y);

        if (moving.compareAndSet(false, true)) {
            // Start worker thread
            workerThread = new Thread(this::movementLoop, "Pet-Movement-Thread");
            workerThread.setDaemon(true);
            workerThread.start();
        }
    }

    /**
     * Stops movement (mouse left the canvas).
     */
    public void stopMoving() {
        moving.set(false);
        // workerThread will exit naturally; no UI change besides stopping movement
    }

    private void movementLoop() {
        try {
            while (moving.get()) {
                boolean stillMoving = pet.moveTowardsTarget();
                // Request view redraw on JavaFX thread
                Platform.runLater(view::draw);

                if (!stillMoving) {
                    // reached target
                    moving.set(false);
                    break;
                }
                try {
                    Thread.sleep(16); // ~60 FPS
                } catch (InterruptedException ignored) {
                    break;
                }
            }
        } finally {
            moving.set(false);
        }
    }

    // view calls these to read pet position
    public double getPetX() {
        return pet.getX();
    }

    public double getPetY() {
        return pet.getY();
    }
}