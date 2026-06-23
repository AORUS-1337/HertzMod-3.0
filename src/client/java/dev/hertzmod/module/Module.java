package dev.hertzmod.module;

import java.util.ArrayList;
import java.util.List;

public class Module {

    public enum Category {
        MOVEMENT,
        RENDER,
        MISC
    }

    private boolean expanded = false;
    private double value = 1.0;
    private double animatedValue = 1.0;

    public boolean isExpanded() { return expanded; }
    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }
    public double getValue() { return value; }
    public void setValue(double v) { value = v; }

    public double getAnimatedValue() { return animatedValue; }
    public void setAnimatedValue(double v) { animatedValue = v; }

    private String name;
    private Category category;
    private boolean enabled;

    public Module(String name, Category category) {
        this.name = name;
        this.category = category;
        this.enabled = false;
    }

    // ===== 新增字段 =====
    private int keyBind = -1;
    private boolean waitingBind = false;

    // ===== Getter / Setter =====
    public int getKeyBind() { return keyBind; }

    public void setKeyBind(int key) {
        this.keyBind = key;
    }

    public boolean isWaitingBind() {
        return waitingBind;
    }

    public void setWaitingBind(boolean waiting) {
        this.waitingBind = waiting;
    }

    public void toggle() {
        this.enabled = !this.enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }
}
