package pokemon;

public class Squirtle extends Water {
    private int specialMoveDamage;

    public Squirtle(int health, int specialMoveDamage) {
        super("Squirtle", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
