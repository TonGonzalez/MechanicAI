package com.ayrton.MechanicAI.enums;

public enum Defects{
    TIRE_WEAR("Problem: Uneven rubber erosion", CarPart.WHEELS),
    TIRE_PUNCTURE("Problem: Air pressure loss", CarPart.WHEELS),
    WHEEL_MISALIGNMENT("Problem: Improper wheel angle", CarPart.WHEELS),
    WHEEL_BENT("Problem: Rim physical damage", CarPart.WHEELS),
    LOW_BATTERY("Problem: Insufficient electric charge", CarPart.BATTERY),
    ALTERNATOR_FAILURE("Problem: Charging system failure", CarPart.BATTERY),
    HEADLIGHT_BURNOUT("Problem: Defective light bulb", CarPart.HEADLIGHTS),
    STEERING_VIBRATION("Problem: Shaking steering control", CarPart.STEERINGWHEEL),
    BRAKE_FAILURE("Problem: Loss of braking", CarPart.BRAKE),
    BRAKE_SQUEAL("Problem: High-pitched friction noise", CarPart.BRAKE),
    THROTTLE_LAG("Problem: Delayed acceleration response", CarPart.ACCELERATOR),
    ENGINE_OVERHEATING("Problem: Excessive thermal levels", CarPart.ENGINE),
    ENGINE_SMOKING("Problem: Visible exhaust fumes", CarPart.ENGINE);
    
    private String defect;
    private CarPart carPart;

    Defects(String defect, CarPart carPart) {
        this.defect = defect;
        this.carPart = carPart;
    }
}
