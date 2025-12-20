package com.heroes;
import java.util.List;
public interface UnitTargetPathFinder {
    List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList);
}