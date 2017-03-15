package model;

import java.util.Optional;

import model.Character.Hair;
import utilities.Colors;

/**
 * Builder per la classe Characters.
 */
public class CharacterBuilder {

    private String name;
    private boolean isMale;
    private Colors eyeColor;
    private Optional<Colors> hairColor;
    private Colors skinColor;
    private boolean hasBeard;
    private boolean hasMustache;
    private boolean hasHat;
    private boolean hasEarings;
    private boolean hasGlasses;
    private Hair hairType;
    private String picPath;

    /**
     * 
     */
    public CharacterBuilder() {
        super();
    }

    /**
     * @param name .
     * @return .
     */
    public CharacterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    /**
     * @param male .
     * @return .
     */
    public CharacterBuilder isMale(final Boolean male) {
        this.isMale = male;
        return this;
    }

    /** 
     * @param eyeColor .
     * @return .
     */
    public CharacterBuilder eyeColor(final Colors eyeColor) {
        this.eyeColor = eyeColor;
        return this;
    }

    /**
     * @param hairColor .
     * @return .
     */
    public CharacterBuilder hairColor(final Colors hairColor) {
        this.hairColor = Optional.of(hairColor);
        return this;
    }

    /**
     * @param skinColor .
     * @return .
     */
    public CharacterBuilder skinColor(final Colors skinColor) {
        this.skinColor = skinColor;
        return this;
    }

    /**
     * @param hasBeard .
     * @return .
     */
    public CharacterBuilder hasBeard(final Boolean hasBeard) {
        this.hasBeard = hasBeard;
        return this;
    }

    /**
     * @param hasMustache .
     * @return .
     */
    public CharacterBuilder hasMustache(final Boolean hasMustache) {
        this.hasMustache = hasMustache;
        return this;
    }

    /**
     * @param hasHat .
     * @return .
     */
    public CharacterBuilder hasHat(final Boolean hasHat) {
        this.hasHat = hasHat;
        return this;
    }

    /**
     * @param hasEarings .
     * @return .
     */
    public CharacterBuilder hasEarings(final Boolean hasEarings) {
        this.hasEarings = hasEarings;
        return this;
    }

    /**
     * @param hasGlasses .
     * @return .
     */
    public CharacterBuilder hasGlasses(final Boolean hasGlasses) {
        this.hasGlasses = hasGlasses;
        return this;
    }

    /**
     * @param hairType .
     * @return .
     */
    public CharacterBuilder hairType(final Hair hairType) {
        this.hairType = hairType;
        return this;
    }

    /**
     * @param picPath .
     * @return .
     */
    public CharacterBuilder picPath(final String picPath) {
        this.picPath = picPath;
        return this;
    }

    /**
     * @return Il personaggio con tutte le proprietà necessarie.
     * @throws IllegalStateException Lanciata nel caso in cui i parametri non siano corretti.
     */
    public Character build() throws IllegalStateException {
        if (name == null || eyeColor == null || skinColor == null) {
            throw new IllegalArgumentException();
        }
        return new Character(name, isMale, eyeColor, hairColor, skinColor, hasBeard, hasMustache, hasHat, hasEarings,
                hasGlasses, hairType, picPath);
    }

}
