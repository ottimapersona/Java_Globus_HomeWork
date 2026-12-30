package Task_22_enum_generics;

public enum VehicleType {
    CAR("Легковой автомобиль"),
    TRUCK("Грузовик"),
    MOTORCYCLE("Мотоцикл");

    private final String displayName;

    VehicleType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
