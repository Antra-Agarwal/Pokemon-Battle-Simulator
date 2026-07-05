package pokemon;

public class Greninja extends Water {
    private int specialMoveDamage;

    public Greninja(int health, int specialMoveDamage) {
        super("Greninja", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
