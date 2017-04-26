package model;

import java.util.List;
import java.util.Set;

/**
 * Define the human player.
 *
 */
public class Human extends Player {

    /**
     * @param characters all the player available for this match
     * @param questionsLeft all the question available at match start.
     */
    public Human(final List<Character> characters, final Set<Question> questionsLeft) {
        super(characters, questionsLeft);
    }
}
