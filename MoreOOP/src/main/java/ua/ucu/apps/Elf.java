package ua.ucu.apps;

import ua.ucu.apps.strategy.ElfKickStrategy;

public class Elf extends Character {

    public Elf() {
        super(10, 10, new ElfKickStrategy());

    }

    @Override
    public String toString() {
        return "Elf{hp=" + this.getHp() + ", power=" + this.getPower() + "}";
    }

}
