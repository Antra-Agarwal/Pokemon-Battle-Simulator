package pokemon;

public class Bulbasaur extends Grass {
    private int specialMoveDamage;

    public Bulbasaur(int health, int specialMoveDamage) {
        super("Bulbasaur", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
