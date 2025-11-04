package com.base;
public class Base {
    String name;
    public Base() {}
    protected Base(String name) { this.name = name; }
    public void print() { System.out.print(name); }
}
