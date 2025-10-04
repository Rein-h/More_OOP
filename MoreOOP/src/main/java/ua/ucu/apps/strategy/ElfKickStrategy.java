package ua.ucu.apps.strategy;

import ua.ucu.apps.Character;

public class ElfKickStrategy extends KickStrategy {
    
    @Override
    public void kick(Character main, Character enemy) {
        if (enemy.getPower() < main.getPower()) {
            enemy.setHp(0);
        }
        else {
            main.setPower(main.getPower() - 1);
        }
    }
    
}
