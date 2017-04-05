package application;

import controller.Controller;
import controller.ControllerImpl;

/***/
public final class Game {

    private Game() {
    }

    /**
     * @param args
     *            .
     */
    public static void main(final String[] args) {
        final Controller controller = new ControllerImpl();
        controller.startGame();
    }

}
