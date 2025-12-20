package com.heroes;
import java.util.List;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.Set;
import java.util.Comparator;
import java.util.Collections;
public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    private static final int[][] DIRECTIONS = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };
    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        int startX = attackUnit.getX();
        int startY = attackUnit.getY();
        int targetX = targetUnit.getX();
        int targetY = targetUnit.getY();

        Set<String> occupied = new HashSet<>();
        for (Unit unit : existingUnitList) {
            if (unit != attackUnit && unit != targetUnit && unit.isAlive()) {
                occupied.add(unit.getX() + "," + unit.getY());
            }
        }

        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingInt(n -> n.f));
        Set<String> closedSet = new HashSet<>();

        Node startNode = new Node(startX, startY, 0, heuristic(startX, startY, targetX, targetY), null);
        openSet.add(startNode);

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.x == targetX && current.y == targetY) {
                return reconstructPath(current);
            }

            closedSet.add(current.x + "," + current.y);

            for (int[] dir : DIRECTIONS) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];

                if (!isValid(newX, newY) || occupied.contains(newX + "," + newY)) {
                    continue;
                }

                if (closedSet.contains(newX + "," + newY)) {
                    continue;
                }

                int newG = current.g + 1;
                Node neighbor = findNode(openSet, newX, newY);

                if (neighbor == null) {
                    neighbor = new Node(newX, newY, newG, heuristic(newX, newY, targetX, targetY), current);
                    openSet.add(neighbor);
                } else if (newG < neighbor.g) {
                    neighbor.g = newG;
                    neighbor.f = newG + neighbor.h;
                    neighbor.parent = current;
                }
            }
        }

        return new ArrayList<>();
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }

    private int heuristic(int x1, int y1, int x2, int y2) {
        return Math.max(Math.abs(x1 - x2), Math.abs(y1 - y2));
    }

    private Node findNode(PriorityQueue<Node> set, int x, int y) {
        for (Node node : set) {
            if (node.x == x && node.y == y) return node;
        }
        return null;
    }

    private List<Edge> reconstructPath(Node node) {
        List<Edge> path = new ArrayList<>();
        while (node != null) {
            path.add(new Edge(node.x, node.y));
            node = node.parent;
        }
        Collections.reverse(path);
        return path;
    }

    private static class Node {
        int x, y;
        int g, h, f;
        Node parent;

        Node(int x, int y, int g, int h, Node parent) {
            this.x = x;
            this.y = y;
            this.g = g;
            this.h = h;
            this.f = g + h;
            this.parent = parent;
        }
    }
}