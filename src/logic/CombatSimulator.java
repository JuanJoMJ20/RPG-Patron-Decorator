package logic;

import model.Hero;

public class CombatSimulator {
    
    public static String fight(Hero hero, Enemy enemy) {
        StringBuilder battleLog = new StringBuilder();
        
        battleLog.append("¡COMIENZA LA BATALLA!\n");
        battleLog.append("----------------------------\n");
        battleLog.append("Héroe: ").append(hero.getDescription()).append("\n");
        battleLog.append("Estadísticas -> Vida: ").append(hero.getHealthPoints())
                 .append(" | Ataque: ").append(hero.getAttackPoints())
                 .append(" | Defensa: ").append(hero.getDefensePoints()).append("\n\n");

        battleLog.append("Enemigo: ").append(enemy.getName()).append("\n");
        battleLog.append("Estadísticas -> Vida: ").append(enemy.getHealthPoints())
                 .append(" | Ataque: ").append(enemy.getAttackPoints())
                 .append(" | Defensa: ").append(enemy.getDefensePoints()).append("\n\n");

        // Cálculo de daño básico (Ataque de uno menos la defensa del otro)
        int damageToEnemy = Math.max(1, hero.getAttackPoints() - enemy.getDefensePoints());
        int damageToHero = Math.max(1, enemy.getAttackPoints() - hero.getDefensePoints());

        battleLog.append("⚔️ El héroe ataca causando ").append(damageToEnemy).append(" puntos de daño.\n");
        battleLog.append("🛡️ El enemigo ataca causando ").append(damageToHero).append(" puntos de daño.\n\n");

        if (damageToEnemy > damageToHero) {
            battleLog.append("🏆 ¡El héroe tiene la ventaja y gana este asalto!");
        } else if (damageToHero > damageToEnemy) {
            battleLog.append("💀 ¡El enemigo fue más fuerte en este asalto!");
        } else {
            battleLog.append("🤝 ¡Es un empate! Ambos sufrieron el mismo daño.");
        }

        return battleLog.toString();
    }
}