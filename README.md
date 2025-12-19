# Heroes Battle Simulation

Проект реализует систему пошаговых сражений для стратегической игры.

## Основные компоненты

1. **SimulateBattleImpl** - симулятор боя между армиями
2. **UnitTargetPathFinderImpl** - поиск пути для юнитов (алгоритм A*)
3. **SuitableForAttackUnitsFinderImpl** - определение доступных для атаки юнитов
4. **GeneratePresetImpl** - генератор армий в рамках ограничения по очкам

## Использование

```java
// Создание симулятора
PrintBattleLog logger = // реализация логгера
SimulateBattle battle = new SimulateBattleImpl(logger);

// Запуск симуляции
battle.simulate(playerArmy, computerArmy);