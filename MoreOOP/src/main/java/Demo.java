import ua.ucu.apps.GameManager;
import ua.ucu.apps.CharacterFactory;

public class Demo {
    public static void main(String[] args) {
        GameManager gm = new GameManager();
        gm.fight(CharacterFactory.createCharacter(), CharacterFactory.createCharacter());
    }
}
