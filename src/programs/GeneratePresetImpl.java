package ru.vsu.cs.ryabina.task;

import ru.vsu.cs.ryabina.task_lib.*;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {
    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        List<Unit> computerUnits = new ArrayList<>();
        int remainingPoints = maxPoints;
        Map<String, Integer> typeCount = new HashMap<>();

        for (Unit unit : unitList) {
            typeCount.put(unit.getUnitType(), 0);
        }

        List<Unit> sortedUnits = new ArrayList<>(unitList);
        sortedUnits.sort((u1, u2) -> {
            double score1 = (u1.getBaseAttack() * 2.0 + u1.getHealth()) / u1.getCost();
            double score2 = (u2.getBaseAttack() * 2.0 + u2.getHealth()) / u2.getCost();
            return Double.compare(score2, score1);
        });

        for (Unit unit : sortedUnits) {
            int maxPerType = 11;
            int currentCount = typeCount.get(unit.getUnitType());
            int availableByPoints = remainingPoints / unit.getCost();
            int availableByLimit = maxPerType - currentCount;
            int toAdd = Math.min(availableByPoints, availableByLimit);

            for (int i = 0; i < toAdd; i++) {
                Unit newUnit = new Unit(
                        unit.getUnitType() + "_" + UUID.randomUUID().toString().substring(0, 6),
                        unit.getUnitType(),
                        unit.getHealth(),
                        unit.getBaseAttack(),
                        unit.getCost(),
                        unit.getAttackType(),
                        unit.getProgram()
                );
                computerUnits.add(newUnit);
                remainingPoints -= unit.getCost();
                typeCount.put(unit.getUnitType(), currentCount + i + 1);
            }
        }

        return new Army(computerUnits);
    }
}