package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    private static final int[][] DIRECTIONS = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    private static class Node implements Comparable<Node> {
        int x, y;
        double g, h, f;
        Node parent;

        Node(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int compareTo(Node other) {
            return Double.compare(this.f, other.f);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Node node = (Node) obj;
            return x == node.x && y == node.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        // ИСПРАВЛЕНО: getxCoordinate() и getyCoordinate()
        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();
        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();

        boolean[][] blocked = new boolean[27][21];
        for (Unit unit : existingUnitList) {
            if (unit != attackUnit && unit != targetUnit && unit.isAlive()) {
                // ИСПРАВЛЕНО
                blocked[unit.getxCoordinate()][unit.getyCoordinate()] = true;
            }
        }

        PriorityQueue<Node> openSet = new PriorityQueue<>();
        Map<String, Node> allNodes = new HashMap<>();

        Node startNode = new Node(startX, startY);
        startNode.g = 0;
        startNode.h = heuristic(startX, startY, targetX, targetY);
        startNode.f = startNode.h;
        openSet.add(startNode);
        allNodes.put(startX + "," + startY, startNode);

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.x == targetX && current.y == targetY) {
                return reconstructPath(current);
            }

            for (int[] dir : DIRECTIONS) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];

                if (isValid(newX, newY) && !blocked[newX][newY]) {
                    String key = newX + "," + newY;
                    Node neighbor = allNodes.getOrDefault(key, new Node(newX, newY));

                    double tentativeG = current.g + (Math.abs(dir[0]) + Math.abs(dir[1]) == 2 ? 1.414 : 1.0);

                    if (!allNodes.containsKey(key) || tentativeG < neighbor.g) {
                        neighbor.parent = current;
                        neighbor.g = tentativeG;
                        neighbor.h = heuristic(newX, newY, targetX, targetY);
                        neighbor.f = neighbor.g + neighbor.h;

                        if (!allNodes.containsKey(key)) {
                            allNodes.put(key, neighbor);
                            openSet.add(neighbor);
                        } else {
                            openSet.remove(neighbor);
                            openSet.add(neighbor);
                        }
                    }
                }
            }
        }

        return new ArrayList<>();
    }

    private double heuristic(int x1, int y1, int x2, int y2) {
        int dx = Math.abs(x1 - x2);
        int dy = Math.abs(y1 - y2);
        return Math.sqrt(dx * dx + dy * dy);
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < 27 && y >= 0 && y < 21;
    }

    private List<Edge> reconstructPath(Node node) {
        List<Edge> path = new ArrayList<>();
        while (node != null) {
            path.add(0, new Edge(node.x, node.y));
            node = node.parent;
        }
        return path;
    }
}