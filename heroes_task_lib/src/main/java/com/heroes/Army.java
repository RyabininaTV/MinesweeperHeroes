package com.heroes;
import java.util.ArrayList;
import java.util.List;
public class Army {
    private List<Unit> units;
    private int points;

    public Army() {
        this.units = new ArrayList<>();
        this.points = 0;
    }

    public List<Unit> getUnits() { return units; }
    public int getPoints() { return points; }

    public void addUnit(Unit unit) {
        units.add(unit);
        points += unit.getCost();
    }

    public void removeUnit(Unit unit) {
        units.remove(unit);
        points -= unit.getCost();
    }
}