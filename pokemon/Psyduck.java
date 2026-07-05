package pokemon;

public class Psyduck extends Water {
    private int specialMoveDamage;

    public Psyduck(int health, int specialMoveDamage) {
        super("Psyduck", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
