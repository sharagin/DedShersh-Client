package com.dedshersh.client.module.setting;

public class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;

    public NumberSetting(String name, double defaultValue, double min, double max, double step) {
        super(name, defaultValue);
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public double getMin() { return min; }
    public double getMax() { return max; }
    public double getStep() { return step; }

    @Override
    public void setValue(Double value) {
        double clamped = Math.max(min, Math.min(max, value));
        double snapped = Math.round(clamped / step) * step;
        this.value = Math.round(snapped * 100.0) / 100.0;
    }

    public void increment() { setValue(this.value + step); }
    public void decrement() { setValue(this.value - step); }
}
