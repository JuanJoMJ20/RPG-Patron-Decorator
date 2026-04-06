package logic;

public class Enemy {
    private String name;
    private int healthPoints;
    private int attackPoints;
    private int defensePoints;

    public Enemy(String name, int healthPoints, int attackPoints, int defensePoints) {
        this.name = name;
        this.healthPoints = healthPoints;
        this.attackPoints = attackPoints;
        this.defensePoints = defensePoints;
    }

    public String getName() { return name; }
    public int getHealthPoints() { return healthPoints; }
    public int getAttackPoints() { return attackPoints; }
    public int getDefensePoints() { return defensePoints; }
}