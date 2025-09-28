package com.example.algorithms.Arlankadyr.metrics;

public final class Metrics {

    public long comparisons;
    public long moves;
    public int maxDepth;

    private int depth;

    public void incrementComparison() {
        comparisons++;
    }

    public void addComparisons(long k) {
        comparisons += k;
    }

    public void incrementMove() {
        moves++;
    }

    public void addMoves(long k) {
        moves += k;
    }

    public void enter() {
        depth++;
        if (depth > maxDepth) {
            maxDepth = depth;
        }
    }

    public void leave() {
        depth--;
    }

    public void reset() {
        comparisons = 0;
        moves = 0;
        maxDepth = 0;
        depth = 0;
    }

    @Override
    public String toString() {
        return String.format("Comparisons: %d, Moves: %d, Max Depth: %d", comparisons, moves, maxDepth);
    }
}
