package ua.ucu.apps;

import ua.ucu.apps.strategy.HobbitKickStrategy;

public class Hobbit extends Character {

    public Hobbit() {
        super(0, 3, new HobbitKickStrategy());
    }

    @Override
    public String toString() {
        return "Hobbit{hp=" + this.getHp() + ", power=" + this.getPower() + "}";
    }

}
