package com.ayrton.MechanicAI.enums;

public enum CarPart {
    WHEELS("M", "Mechanical"),
    ENGINE("M", "Mechanical"),
    ACCELERATOR("M", "Mechanical"),
    BRAKE("M", "Mechanical"),
    HEADLIGHTS("E", "Electrical"),
    BATTERY("E", "Electrical"),
    STEERINGWHEEL("E", "Electrical");


    private final String group;
    private final String typeGroup;

    CarPart(String group, String typeGroup) {
        this.group = group;
        this.typeGroup = typeGroup;
    }

    public String getGroup() {
        return group;
    }

    public String getTypeGroup() {
        return typeGroup;
    }

}