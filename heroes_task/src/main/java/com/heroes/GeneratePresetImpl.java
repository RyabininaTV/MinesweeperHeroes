package com.heroes;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class GeneratePresetImpl implements GeneratePreset {
    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army army = new Army();
        List<Unit> sortedUnits = new ArrayList<>(unitList);

        Collections.sort(sortedUnits, Comparator
                .comparingDouble((Unit u) -> (double) u.getBaseAttack() / u.getCost())
                .thenComparingDouble((Unit u) -> (double) u.getHealth() / u.getCost())
                .reversed()
        );

        int remainingPoints = maxPoints;
        int[] unitCount = new int[4];

        for (Unit unit : sortedUnits) {
            int maxCount = 11;
            int affordableCount = remainingPoints / unit.getCost();
            int countToAdd = Math.min(maxCount, affordableCount);

            if (countToAdd > 0) {
                for (int i = 0; i < countToAdd; i++) {
                    Unit newUnit = new Unit(
                            unit.getName() + "_" + (i + 1),
                            unit.getUnitType(),
                            unit.getHealth(),
                            unit.getBaseAttack(),
                            unit.getCost(),
                            unit.getAttackType()
                    );
                    army.addUnit(newUnit);
                    remainingPoints -= unit.getCost();
                }
            }

            if (remainingPoints <= 0) break;
        }

        return army;
    }
}