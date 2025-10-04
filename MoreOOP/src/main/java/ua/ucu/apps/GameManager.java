package ua.ucu.apps;

public class GameManager {

    public void fight(Character c1, Character c2) {
        int round = 1;
        System.out.println("Fighter 1: " + c1);
        System.out.println("Fighter 2: " + c2);
        System.out.println("==================================");

        while (c1.isAlive() && c2.isAlive()) {
            System.out.println("Round " + round + " fight!");

            if (c1 instanceof Hobbit && c2 instanceof Hobbit) {
                System.out.println("We can't fight, let's be friends!");
                break;
            }

            int c1HpBefore = c1.getHp();
            int c2HpBefore = c2.getHp();

            c1.kick(c2);
            System.out.println(c1.getClass().getSimpleName() + " hits " + 
            c2.getClass().getSimpleName() + " for " + (c2HpBefore - c2.getHp()));

            if (!c2.isAlive()) {
                System.out.println("Fighter 2 has died!");
                break;
            }

            c2.kick(c1);
            System.out.println(c2.getClass().getSimpleName() + " hits " + 
            c1.getClass().getSimpleName() + " for " + (c1HpBefore - c1.getHp()));

            if (!c1.isAlive()) {
                System.out.println("Fighter 1 has died!");
                break;
            }

            System.out.println("Current HP -> Fighter 1: " + c1.getHp() + ", Fighter 2: " + c2.getHp());
            System.out.println("------------------------------");

            round++;
        }

        if (!(c1 instanceof Hobbit && c2 instanceof Hobbit)) {
            if (!c1.isAlive() && !c2.isAlive()) {
                System.out.println("Draw!");
            } else if (c1.isAlive()) {
                System.out.println("Fighter 1 wins!");
            } else {
                System.out.println("Fighter 2 wins!");
            } 
        }
    }
}


// package ua.ucu.apps;

// public class GameManager {
// 	public void fight(Character c1, Character c2) {
//         int i = 1;
//         System.out.println("Fighter 1:" + c1);
//         System.out.println("Fighter 2:" + c2);

// 		while (c1.isAlive() && c2.isAlive()) {
// 			// System.out.println("Round " + i + " fight!");
//             int c1Hp = c1.getHp();
//             int c2Hp = c2.getHp();
//             // c1.kick(c2);
//             // c2.kick(c1);
//             // System.out.println("Fighter 1 recieves damage of:" + (c1Hp - c1.getHp()));
//             // System.out.println("Fighter 2 recieves damage of:" + (c2Hp - c2.getHp()));
//             // i++;
//             c1.kick(c2);
//             if (!c2.isAlive()) {
//                 System.out.println("Fighter 2 received damage of: " + (c2Hp - c2.getHp()));
//                 System.out.println("Fighter 2 has died!");
//                 break; // виходимо — бо другий уже не може бити
//             }

//             // якщо живий — відповідає
//             c2.kick(c1);
//             if (!c1.isAlive()) {
//                 System.out.println("Fighter 1 received damage of: " + (c1Hp - c1.getHp()));
//                 System.out.println("Fighter 1 has died!");
//                 break;
//             }

//             // якщо обидва живі — показуємо шкоду
//             System.out.println("Fighter 1 received damage of: " + (c1Hp - c1.getHp()));
//             System.out.println("Fighter 2 received damage of: " + (c2Hp - c2.getHp()));
//             System.out.println("Current HP -> Fighter 1: " + c1.getHp() + ", Fighter 2: " + c2.getHp());
//             System.out.println("----------------------------");

//             i++;
// 		}
//         // if (c1.getHp() == 0 && c2.getHp() == 0) {
//         //     System.out.println("Draw!");
//         // }
//         // else if (c1.isAlive()) {
//         //     System.out.println("Fighter 1 wins!");
//         // }
//         // else {
//         //     System.out.println("Fighter 2 wins!");
//         // }
// 	}
// }
