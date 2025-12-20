package com.heroes;
public class EdgeDistance extends Edge {
    private int distance;

    public EdgeDistance(int x, int y, int distance) {
        super(x, y);
        this.distance = distance;
    }

    public int getDistance() { return distance; }
    public void setDistance(int distance) { this.distance = distance; }
}