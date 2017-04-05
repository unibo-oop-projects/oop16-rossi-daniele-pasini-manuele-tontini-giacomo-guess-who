package application;

import controller.Controller;
import controller.ControllerImpl;

/***/
public class Game {

    /**
     * 
     * @param args
     */
    public static void main(final String[] args) {
        final Controller controller = new ControllerImpl();
        controller.startGame();
        // ciaooo
    }

}
