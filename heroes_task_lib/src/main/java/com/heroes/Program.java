package com.heroes;
public abstract class Program {
    protected Unit unit;
    protected Army allyArmy;
    protected Army enemyArmy;
    protected int simSpeed;

    public void setUnit(Unit unit) { this.unit = unit; }
    public void setAllyArmy(Army allyArmy) { this.allyArmy = allyArmy; }
    public void setEnemyArmy(Army enemyArmy) { this.enemyArmy = enemyArmy; }
    public void setSimSpeed(int simSpeed) { this.simSpeed = simSpeed; }

    public abstract Unit attack();
}