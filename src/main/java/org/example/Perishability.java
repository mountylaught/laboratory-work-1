package org.example;

//интерфейс срока годности
public interface Perishability {
    double surcharge(double baseCost);
    boolean isExpired(int daysStored);
}
