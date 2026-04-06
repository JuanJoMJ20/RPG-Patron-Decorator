package decorators;

import model.Hero;

public class SteelArmor extends EquipmentDecorator {
    public SteelArmor(Hero hero) {
        super(hero);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", equipado con Armadura de Acero";
    }

    @Override
    public int getDefensePoints() {
        // Aumenta la defensa en 20 puntos
        return super.getDefensePoints() + 20; 
    }
}