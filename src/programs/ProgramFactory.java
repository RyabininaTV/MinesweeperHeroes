package programs;

import com.battle.heroes.army.programs.*;

public class ProgramFactory {

    public static SimulateBattle createSimulateBattle(PrintBattleLog printBattleLog) {
        return new SimulateBattleImpl(printBattleLog);
    }

    public static UnitTargetPathFinder createUnitTargetPathFinder() {
        return new UnitTargetPathFinderImpl();
    }

    public static SuitableForAttackUnitsFinder createSuitableForAttackUnitsFinder() {
        return new SuitableForAttackUnitsFinderImpl();
    }

    public static GeneratePreset createGeneratePreset() {
        return new GeneratePresetImpl();
    }
}