package ru.vsu.cs.ryabina.task;

import ru.vsu.cs.ryabina.task_lib.*;

import java.util.*;

public class SimulateBattleImpl implements SimulateBattle {
    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        List<Unit> allUnits = new ArrayList<>();
        allUnits.addAll(playerArmy.getUnits());
        allUnits.addAll(computerArmy.getUnits());

        while (true) {
            List<Unit> currentRoundUnits = new ArrayList<>();

            for (Unit unit : allUnits) {
                if (unit.isAlive()) {
                    currentRoundUnits.add(unit);
                }
            }

            currentRoundUnits.sort((u1, u2) -> {
                if (u2.getBaseAttack() != u1.getBaseAttack()) {
                    return Integer.compare(u2.getBaseAttack(), u1.getBaseAttack());
                }
                return u2.getName().compareTo(u1.getName());
            });

            boolean roundHadAttack = false;

            for (Unit unit : currentRoundUnits) {
                if (!unit.isAlive()) continue;

                Unit target = unit.getProgram().attack();
                if (target != null && target.isAlive()) {
                    PrintBattleLog.printBattleLog(unit, target);
                    roundHadAttack = true;
                    Thread.sleep(50);
                }

                boolean playerAlive = false;
                boolean computerAlive = false;

                for (Unit u : playerArmy.getUnits()) {
                    if (u.isAlive()) {
                        playerAlive = true;
                        break;
                    }
                }

                for (Unit u : computerArmy.getUnits()) {
                    if (u.isAlive()) {
                        computerAlive = true;
                        break;
                    }
                }

                if (!playerAlive || !computerAlive) {
                    return;
                }
            }

            if (!roundHadAttack) {
                return;
            }
        }
    }
}