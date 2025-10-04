package ua.ucu.apps;

import lombok.AllArgsConstructor;
import lombok.Data;
import ua.ucu.apps.strategy.KickStrategy;

@Data
@AllArgsConstructor

public abstract class Character {
    private int power;
    private int hp;
    private KickStrategy kickStrategy;


    public boolean isAlive() {
        return hp > 0;
    }

    public void kick(Character enemy) {
        kickStrategy.kick(this, enemy);
    }

    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

}
