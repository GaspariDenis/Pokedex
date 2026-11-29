package org.example.vo;

import jdk.jfr.Name;

import java.util.ArrayList;
import java.util.List;

public class Pokemon {
    public String id;
    public String name;

    public List<SlotType> types;

    public Integer hp;

    public Pokemon(String id, String name, Integer hp) {
        this.id = id;
        this.name = name;
        this.hp = hp;
        types = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name + ", hp: " + hp + ", types: " + types.toString();
    }
}
