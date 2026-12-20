package org.example.lr6;

public abstract class InventoryProcess {
    public final String run() {
        prepare();
        count();
        compare();
        return act();
    }
    protected void prepare() {}
    protected abstract void count();
    protected abstract void compare();
    protected abstract String act();
}
