package ru.vsu.cs.ryabina.task;

import ru.vsu.cs.ryabina.task_lib.*;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;
    private static final int[][] DIRECTIONS = {
            {1, 0}, {0, 1}, {-1, 0}, {0, -1},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        boolean[][] blocked = new boolean[WIDTH][HEIGHT];
        for (Unit unit : existingUnitList) {
            if (unit.isAlive() && unit != attackUnit) {
                blocked[unit.getX()][unit.getY()] = true;
            }
        }

        int startX = attackUnit.getX();
        int startY = attackUnit.getY();
        int targetX = targetUnit.getX();
        int targetY = targetUnit.getY();

        int[][] dist = new int[WIDTH][HEIGHT];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[startX][startY] = 0;

        Edge[][] prev = new Edge[WIDTH][HEIGHT];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        pq.offer(new int[]{startX, startY, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int x = current[0];
            int y = current[1];

            if (x == targetX && y == targetY) break;
            if (current[2] > dist[x][y]) continue;

            for (int[] dir : DIRECTIONS) {
                int nx = x + dir[0];
                int ny = y + dir[1];

                if (nx >= 0 && nx < WIDTH && ny >= 0 && ny < HEIGHT && !blocked[nx][ny]) {
                    int newDist = dist[x][y] + 1;
                    if (newDist < dist[nx][ny]) {
                        dist[nx][ny] = newDist;
                        prev[nx][ny] = new Edge(x, y);
                        pq.offer(new int[]{nx, ny, newDist});
                    }
                }
            }
        }

        if (dist[targetX][targetY] == Integer.MAX_VALUE) {
            return new ArrayList<>();
        }

        List<Edge> path = new ArrayList<>();
        int x = targetX, y = targetY;
        while (x != startX || y != startY) {
            path.add(0, new Edge(x, y));
            Edge p = prev[x][y];
            x = p.getX();
            y = p.getY();
        }
        path.add(0, new Edge(startX, startY));

        return path;
    }
}