package pokemon;

public class Pikachu extends Electric {
    private int specialMoveDamage;

    public Pikachu(int health, int specialMoveDamage) {
        super("Pikachu", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
