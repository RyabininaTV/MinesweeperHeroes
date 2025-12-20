package com.heroes;
public class Edge {
    private int x;
    private int y;

    public Edge(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Edge edge = (Edge) obj;
        return x == edge.x && y == edge.y;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }
}