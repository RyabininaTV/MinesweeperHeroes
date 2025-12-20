package com.heroes;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog logger;

    public SimulateBattleImpl(PrintBattleLog logger) {
        this.logger = logger;
    }

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        List<Unit> allUnits = new ArrayList<>();
        allUnits.addAll(playerArmy.getUnits());
        allUnits.addAll(computerArmy.getUnits());

        while (hasAliveUnits(playerArmy) && hasAliveUnits(computerArmy)) {
            List<Unit> aliveUnits = new ArrayList<>();
            for (Unit unit : allUnits) {
                if (unit.isAlive()) aliveUnits.add(unit);
            }

            Collections.sort(aliveUnits, Comparator
                    .comparingInt(Unit::getBaseAttack)
                    .reversed()
            );

            for (Unit unit : aliveUnits) {
                if (!unit.isAlive()) continue;

                Unit target = unit.getProgram().attack();
                if (target != null) {
                    target.takeDamage(unit.getBaseAttack());
                    logger.printBattleLog(unit, target);

                    if (!target.isAlive()) {
                        target.setAlive(false);
                    }
                }

                Thread.sleep(100);
            }
        }
    }

    private boolean hasAliveUnits(Army army) {
        for (Unit unit : army.getUnits()) {
            if (unit.isAlive()) return true;
        }
        return false;
    }
}