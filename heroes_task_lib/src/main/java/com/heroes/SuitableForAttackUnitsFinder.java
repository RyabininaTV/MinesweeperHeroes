package com.heroes;
import java.util.List;
public interface SuitableForAttackUnitsFinder {
    List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget);
}