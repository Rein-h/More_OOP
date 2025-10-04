// package ua.ucu.apps;

// import org.reflections.Reflections;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Random;
// import java.util.Set;

// public class CharacterFactory {

//     private static final List<Class<? extends Character>> characterTypes = new ArrayList<>();
//     private static final Random random = new Random();

//     static {
//         Reflections reflections = new Reflections("ua.ucu.apps");
//         Set<Class<? extends Character>> subTypes = reflections.getSubTypesOf(Character.class);
//         characterTypes.addAll(subTypes);
//     }

//     public static Character createCharacter() {
//         int randomNumber = random.nextInt(characterTypes.size());
//         Class<? extends Character> cls = characterTypes.get(randomNumber);
//         try {
//             return cls.getDeclaredConstructor().newInstance();
//         } catch (Exception e) {
//             throw new RuntimeException("Fail");
//         }
//     }
// }

package ua.ucu.apps;

import java.util.List;
import java.util.Random;

public class CharacterFactory {

    public static List<Class<?>> characterTypes = 
            List.of(Hobbit.class, King.class, Knight.class, Elf.class);
    private static final Random random = new Random();

    public static Character createCharacter() {
        int randomNumber = random.nextInt(characterTypes.size());
        switch (randomNumber) {
            case 0:
                return new Hobbit();
            case 1:
                return new King();
            case 2:
                return new Knight();
            case 3:
                return new Elf();
            default:
                throw new IllegalStateException("Unexpected index");

        }
    }   
}
