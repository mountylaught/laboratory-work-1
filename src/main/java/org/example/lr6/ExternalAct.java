package org.example.lr6;

public class ExternalAct implements ActFormat {
    public String format(int counted, int difference) {
        return counted + ";" + difference;
    }
}
