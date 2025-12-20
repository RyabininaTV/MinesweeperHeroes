package com.heroes;
import java.util.List;
public interface GeneratePreset {
    Army generate(List<Unit> unitList, int maxPoints);
}