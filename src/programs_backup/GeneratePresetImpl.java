package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        if (unitList == null || unitList.isEmpty() || maxPoints <= 0) {
            return new Army(new ArrayList<>()); // Один параметр
        }

        List<Unit> selectedUnits = new ArrayList<>();
        int remainingPoints = maxPoints;

        List<Unit> sortedUnits = new ArrayList<>(unitList);
        sortedUnits.sort((u1, u2) -> {
            double efficiency1 = calculateEfficiency(u1);
            double efficiency2 = calculateEfficiency(u2);
            return Double.compare(efficiency2, efficiency1);
        });

        Map<String, Integer> typeCount = new HashMap<>();

        for (Unit unit : sortedUnits) {
            String type = unit.getUnitType();
            int currentCount = typeCount.getOrDefault(type, 0);

            if (currentCount < 11 && unit.getCost() <= remainingPoints) {
                selectedUnits.add(unit);
                remainingPoints -= unit.getCost();
                typeCount.put(type, currentCount + 1);
            }
        }

        if (remainingPoints > 0) {
            sortedUnits.sort(Comparator.comparingInt(Unit::getCost));

            for (Unit unit : sortedUnits) {
                String type = unit.getUnitType();
                int currentCount = typeCount.getOrDefault(type, 0);

                if (currentCount < 11 && unit.getCost() <= remainingPoints) {
                    selectedUnits.add(unit);
                    remainingPoints -= unit.getCost();
                    typeCount.put(type, currentCount + 1);
                }
            }
        }

        return new Army(selectedUnits); // Один параметр
    }

    private double calculateEfficiency(Unit unit) {
        if (unit.getCost() == 0) return 0;
        return (double) unit.getBaseAttack() / unit.getCost() +
                (double) unit.getHealth() / (unit.getCost() * 10);
    }
}