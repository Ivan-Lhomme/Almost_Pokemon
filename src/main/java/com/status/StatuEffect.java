package com.status;

import com.models.IEffect;

public abstract class StatuEffect implements IEffect {
    protected String name;

    public StatuEffect(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
