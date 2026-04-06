package decorators;

import model.Hero;

public class StrengthBuff extends EquipmentDecorator {
    public StrengthBuff(Hero hero) {
        super(hero);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (Aura de Fuerza Activa)";
    }

    @Override
    public int getAttackPoints() {
        return super.getAttackPoints() + 5;
    }

    @Override
    public int getHealthPoints() {
        return super.getHealthPoints() + 20;
    }
}