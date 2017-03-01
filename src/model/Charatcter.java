package model;

import java.util.Optional;

import utilities.Colors;

/**
 * Rappresenta i vari personaggi del gioco.
 *
 */
public class Charatcter {
    private final String name;
    private final boolean isMale;
    private final Colors eyeColor;
    private final Optional<Colors> hairColor;
    private final Colors skinColor;
    private final boolean hasBeard;
    private final boolean hasMustache;
    private final boolean hasHat;
    private final boolean hasEarings;
    private final boolean hasGlasses;
    private final Hair hairType;

    /**
     * Tipi di capelli.
     */
    public enum Hair {
        STRAIGHT, CURLY, BALD;
    }

    public Charatcter(String name, boolean isMale, Colors eyeColor, Colors hairColor, Colors skinColor,
            boolean hasBeard, boolean hasMustache, boolean hasHat, boolean hasEarings, boolean hasGlasses,
            Hair hairType) {
        super();
        this.name = name;
        this.isMale = isMale;
        this.eyeColor = eyeColor;
        this.hairColor = Optional.of(hairColor);
        this.skinColor = skinColor;
        this.hasBeard = hasBeard;
        this.hasMustache = hasMustache;
        this.hasHat = hasHat;
        this.hasEarings = hasEarings;
        this.hasGlasses = hasGlasses;
        this.hairType = hairType;
    }

    public String getName() {
        return name;
    }

    public boolean isMale() {
        return isMale;
    }

    public Optional<Colors> getHairColor() {
        return hairColor;
    }

    public Colors getSkinColor() {
        return skinColor;
    }

    public boolean hasBeard() {
        return hasBeard;
    }

    public boolean hasMustache() {
        return hasMustache;
    }

    public boolean hasHat() {
        return hasHat;
    }

    public boolean hasEarings() {
        return hasEarings;
    }

    public boolean hasGlasses() {
        return hasGlasses;
    }

    public Hair getHairType() {
        return hairType;
    }

    public Colors getEyeColor() {
        return eyeColor;
    }
}
