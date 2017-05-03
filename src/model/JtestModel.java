package model;

import static org.junit.Assert.assertFalse;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import model.Character.Colors;
import model.Character.Dress;
import model.Question.TYPE;
import model.exception.NoMoreQuestionAvailableException;
import model.exception.PendingAIGuessingCharacter;
import model.exception.UserLiedException;

/***/
public class JtestModel {

    private Model model;

    /***/
    @Before
    public void initialise() {
        final CharacterBuilder builder = new CharacterBuilder();
        final List<Character> characters = new ArrayList<>();
        characters.add(builder.name("Giacomo")
                .eyeColor(Colors.BROWN)
                .hairColor(Colors.BROWN)
                .hairType(Character.Hair.STRAIGHT)
                .beardColor(Colors.BLACK)
                .mustacheColor(Colors.BLACK)
                .hasEarrings(false)
                .hasGlasses(true)
                .hasHat(false)
                .isMale(true)
                .skinColor(Colors.PINK)
                .dressType(Dress.JACKET)
                .picPath("")
                .build());

        model = new ModelImpl(characters);
        model.humanHasChosenCharacter(characters.get(0));
    }

    /***/
    @Test
    public void testQuestion() {
        if (model.isHumanTurn()) {
            assertFalse(model.askToAI(new Question("Ha il cappello", x-> x.hasHat(), TYPE.HAT)));
        }
    }

    /**
     * 
     * @throws NoMoreQuestionAvailableException 
     * @throws PendingAIGuessingCharacter 
     */
    @Test (expected = IllegalStateException.class)
    public void testNotHumanTurnException() throws NoMoreQuestionAvailableException, PendingAIGuessingCharacter {
        if (!model.isHumanTurn()) {
            model.askToAI(new Question("Ha il cappello", x-> x.hasHat(), TYPE.HAT));
        } else {
            model.getAInextQuestion();
        }
    }

    /***
     * 
     * @throws NoMoreQuestionAvailableException .
     * @throws UserLiedException .
     */
    @Test (expected = UserLiedException.class)
    public void testUserLie() throws NoMoreQuestionAvailableException, UserLiedException {
        if (!model.isHumanTurn()) {
            model.humanAnswered(new Question("Ha gli occhiali?", x-> x.hasGlasses(), TYPE.GLASSES), false);
        } else {
            model.askToAI(new Question("Ha gli occhiali?", x-> x.hasGlasses(), TYPE.GLASSES));
            model.humanAnswered(new Question("Ha gli occhiali?", x-> x.hasGlasses(), TYPE.GLASSES), false);
        }
    }


}
