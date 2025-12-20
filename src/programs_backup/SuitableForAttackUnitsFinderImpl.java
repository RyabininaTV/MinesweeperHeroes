package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();

        for (List<Unit> row : unitsByRow) {
            if (row == null || row.isEmpty()) {
                continue;
            }

            for (Unit unit : row) {
                if (!unit.isAlive()) {
                    continue;
                }

                boolean isBlocked = false;

                // ИСПРАВЛЕНО: getyCoordinate()
                if (isLeftArmyTarget) {
                    isBlocked = row.stream()
                            .anyMatch(other -> other != unit &&
                                    other.isAlive() &&
                                    other.getyCoordinate() > unit.getyCoordinate());
                } else {
                    isBlocked = row.stream()
                            .anyMatch(other -> other != unit &&
                                    other.isAlive() &&
                                    other.getyCoordinate() < unit.getyCoordinate());
                }

                if (!isBlocked) {
                    suitableUnits.add(unit);
                }
            }
        }

        return suitableUnits;
    }
}