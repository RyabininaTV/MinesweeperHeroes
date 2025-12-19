package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog;

    // Конструктор по умолчанию - необходим для загрузки игры через рефлексию
    public SimulateBattleImpl() {
        this(null); // Передаем null, так как игра сама создаст PrintBattleLog
    }

    // Основной конструктор с зависимостью
    public SimulateBattleImpl(PrintBattleLog printBattleLog) {
        this.printBattleLog = printBattleLog;
    }

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        while (true) {
            // Проверяем условие окончания битвы
            if (!hasAliveUnits(playerArmy) || !hasAliveUnits(computerArmy)) {
                break;
            }

            // Собираем все живые юниты из обеих армий
            List<Unit> allAliveUnits = getAllAliveUnits(playerArmy, computerArmy);

            // Сортируем по убыванию атаки
            allAliveUnits.sort((u1, u2) -> Integer.compare(u2.getBaseAttack(), u1.getBaseAttack()));

            // Каждый юнит совершает ход
            for (Unit unit : allAliveUnits) {
                if (!unit.isAlive()) continue;

                // Проверяем условие окончания битвы после каждого действия
                if (!hasAliveUnits(playerArmy) || !hasAliveUnits(computerArmy)) {
                    return;
                }

                // Получаем цель для атаки
                Unit target = unit.getProgram().attack();

                if (target != null && printBattleLog != null) {
                    printBattleLog.printBattleLog(unit, target);
                }

                // Проверяем прерывание потока
                if (Thread.interrupted()) {
                    throw new InterruptedException();
                }
            }
        }
    }

    // Вспомогательный метод для проверки наличия живых юнитов
    private boolean hasAliveUnits(Army army) {
        for (Unit unit : army.getUnits()) {
            if (unit.isAlive()) {
                return true;
            }
        }
        return false;
    }

    // Вспомогательный метод для получения всех живых юнитов
    private List<Unit> getAllAliveUnits(Army army1, Army army2) {
        List<Unit> allAliveUnits = new ArrayList<>();

        addAliveUnitsFromArmy(army1, allAliveUnits);
        addAliveUnitsFromArmy(army2, allAliveUnits);

        return allAliveUnits;
    }

    private void addAliveUnitsFromArmy(Army army, List<Unit> resultList) {
        for (Unit unit : army.getUnits()) {
            if (unit.isAlive()) {
                resultList.add(unit);
            }
        }
    }
}