package com.heroes;
import java.util.List;
import java.util.ArrayList;
public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {
    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();

        if (isLeftArmyTarget) {
            for (List<Unit> row : unitsByRow) {
                for (int i = 0; i < row.size(); i++) {
                    Unit unit = row.get(i);
                    if (unit != null && unit.isAlive()) {
                        boolean blocked = false;
                        for (int j = i + 1; j < row.size(); j++) {
                            if (row.get(j) != null && row.get(j).isAlive()) {
                                blocked = true;
                                break;
                            }
                        }
                        if (!blocked) suitableUnits.add(unit);
                    }
                }
            }
        } else {
            for (List<Unit> row : unitsByRow) {
                for (int i = row.size() - 1; i >= 0; i--) {
                    Unit unit = row.get(i);
                    if (unit != null && unit.isAlive()) {
                        boolean blocked = false;
                        for (int j = i - 1; j >= 0; j--) {
                            if (row.get(j) != null && row.get(j).isAlive()) {
                                blocked = true;
                                break;
                            }
                        }
                        if (!blocked) suitableUnits.add(unit);
                    }
                }
            }
        }

        return suitableUnits;
    }
}