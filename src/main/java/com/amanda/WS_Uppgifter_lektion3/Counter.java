package com.amanda.WS_Uppgifter_lektion3;

public class Counter {
    private int id;
    private int value;

    public Counter(int id, int value) {
        this.id = id;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public int getValue() {
        return value;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
