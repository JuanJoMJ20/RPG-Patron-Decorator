package decorators;

import model.Hero;

public class FireSword extends EquipmentDecorator {
    public FireSword(Hero hero) {
        super(hero);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", empuñando una Espada de Fuego";
    }

    @Override
    public int getAttackPoints() {
        // Aumenta el ataque en 15 puntos
        return super.getAttackPoints() + 15; 
    }
}