package org.example.vo;

public class SlotType {
    public String slot;
    public TipoAPI type;

    public SlotType(String slot, TipoAPI type) {
        this.slot = slot;
        this.type = type;
    }

    @Override
    public String toString() {
        return type.toString();
    }
}
