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
            // Проверяем, что ряд не пустой
            if (row == null || row.isEmpty()) {
                continue;
            }

            for (Unit unit : row) {
                // Проверяем, что юнит жив
                if (!unit.isAlive()) {
                    continue;
                }

                boolean isBlocked = false;

                // Определяем направление для проверки блокировки
                if (isLeftArmyTarget) {
                    // Для левой армии: проверяем, есть ли кто-то справа (с большей Y)
                    isBlocked = row.stream()
                            .anyMatch(other -> other != unit &&
                                    other.isAlive() &&
                                    other.getY() > unit.getY());
                } else {
                    // Для правой армии: проверяем, есть ли кто-то слева (с меньшей Y)
                    isBlocked = row.stream()
                            .anyMatch(other -> other != unit &&
                                    other.isAlive() &&
                                    other.getY() < unit.getY());
                }

                if (!isBlocked) {
                    suitableUnits.add(unit);
                }
            }
        }

        return suitableUnits;
    }
}