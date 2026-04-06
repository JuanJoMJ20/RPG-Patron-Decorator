package model;

public class BasicHero implements Hero {
    @Override
    public String getDescription() {
        return "Héroe Novato";
    }

    @Override
    public int getAttackPoints() {
        return 10;
    }

    @Override
    public int getDefensePoints() {
        return 10;
    }

    @Override
    public int getHealthPoints() {
        return 100;
    }
}