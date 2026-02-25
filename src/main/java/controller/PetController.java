package controller;

import model.Pet;
import view.VirtualPetView;

public class PetController {
    private Pet pet;
    private VirtualPetView view;

    public PetController(VirtualPetView view) {
        this.view = view;
        this.pet = new Pet(50, 50); // starting position
    }

    public Pet getPet() {
        return pet;
    }

    public void update() {
        pet.moveTowardsTarget(2); // speed in pixels per frame
        view.updateCanvas(pet.getX(), pet.getY());
    }

    public void setTarget(double x, double y) {
        pet.setTarget(x, y);
    }

    public void stopPet() {
        pet.stopMoving();
    }
}