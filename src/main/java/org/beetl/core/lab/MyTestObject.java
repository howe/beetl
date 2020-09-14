package org.beetl.core.lab;

public class MyTestObject {
    String name;

    public MyTestObject() {
    }

    public MyTestObject(String name) {
        super();
        this.name = name;
    }

    public MyTestObject self() {
        return this;
    }
}
