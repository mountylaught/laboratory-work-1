package org.example.lr5;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Category implements StockNode {
    private final List<StockNode> children = new ArrayList<>();

    public void add(StockNode node) {
        Objects.requireNonNull(node);
        if (node == this || node instanceof Category category && category.contains(this)) {
            throw new IllegalArgumentException("Cycle");
        }
        children.add(node);
    }

    public void remove(StockNode node) {
        children.remove(node);
    }

    private boolean contains(StockNode target) {
        for (StockNode child : children) {
            if (child == target || child instanceof Category category && category.contains(target)) {
                return true;
            }
        }
        return false;
    }

    public double total() {
        double result = 0;
        for (StockNode child : children) {
            result += child.total();
        }
        return result;
    }
}
