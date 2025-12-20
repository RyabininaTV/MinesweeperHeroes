package com.heroes;
public class Unit {
    private String name;
    private String unitType;
    private int health;
    private int baseAttack;
    private int cost;
    private String attackType;
    private Program program;
    private boolean isAlive;
    private int x;
    private int y;

    public Unit(String name, String unitType, int health, int baseAttack, int cost, String attackType) {
        this.name = name;
        this.unitType = unitType;
        this.health = health;
        this.baseAttack = baseAttack;
        this.cost = cost;
        this.attackType = attackType;
        this.isAlive = true;
    }

    public String getName() { return name; }
    public String getUnitType() { return unitType; }
    public int getHealth() { return health; }
    public int getBaseAttack() { return baseAttack; }
    public int getCost() { return cost; }
    public String getAttackType() { return attackType; }
    public Program getProgram() { return program; }
    public boolean isAlive() { return isAlive; }
    public int getX() { return x; }
    public int getY() { return y; }

    public void setProgram(Program program) { this.program = program; }
    public void setAlive(boolean alive) { isAlive = alive; }
    public void setPosition(int x, int y) { this.x = x; this.y = y; }
    public void takeDamage(int damage) { this.health -= damage; if(health <= 0) isAlive = false; }
}