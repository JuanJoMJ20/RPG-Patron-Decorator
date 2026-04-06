package decorators;

import model.Hero;

public abstract class EquipmentDecorator implements Hero {
    protected Hero hero;

    public EquipmentDecorator(Hero hero) {
        this.hero = hero;
    }

    @Override
    public String getDescription() {
        return hero.getDescription();
    }

    @Override
    public int getAttackPoints() {
        return hero.getAttackPoints();
    }

    @Override
    public int getDefensePoints() {
        return hero.getDefensePoints();
    }

    @Override
    public int getHealthPoints() {
        return hero.getHealthPoints();
    }
}