package model;


import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

import model.Question.TYPE;
import utilities.Colors;

/***/
public class JtestModel {

    private List<Character> characters;
    private Model model;

    /***/
    @Before
    public void initialise() {
        CharacterBuilder builder = new CharacterBuilder();
        characters = new ArrayList<>();
        characters.add(builder.name("Giacomo")
                .eyeColor(Colors.BROWN)
                .hairColor(Colors.BROWN)
                .hairType(Character.Hair.STRAIGHT)
                .hasBeard(false)
                .hasMustache(false)
                .hasEarings(false)
                .hasGlasses(true)
                .hasHat(false)
                .isMale(true)
                .skinColor(Colors.PINK)
                .picPath("")
                .build());

        model = new ModelImpl(characters);
        model.humanHasChoosenCharacter(characters.get(0));

    }

    /***/
    @Test
    public void testQuestion() {
        if (model.isHumanTurn()) {
            assertFalse(model.askToAI(new Question("Ha la barba", x-> x.hasHat(), TYPE.HAT)));
        }
    }

    /***/
    @Test
    public void testQuestionLeft() {
        if (model.isHumanTurn()) {
            Set<Question> questions = new HashSet<>(model.getHumanQuestions());
            Question q = (Question) questions.toArray()[0];
            model.askToAI(q);
            questions.remove(q);
            assertTrue(model.getHumanQuestions().containsAll(questions));
        }
    }

    /**
     * 
     * @throws NoMoreQuestionAvailableException 
     */
    @Test (expected = IllegalStateException.class)
    public void testNotHumanTurnException() throws NoMoreQuestionAvailableException {
        if (!model.isHumanTurn()) {
            model.askToAI(null);
        } else {
            model.getAInextQuestion();
        }
    }

}
