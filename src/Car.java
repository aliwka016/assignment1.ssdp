public class Car.java {
    private String engine;
    private String transmission;
    private int doors;
    private String color;

    // Конструктор закрытый – только Builder может создавать
    private Car(CarBuilder builder) {
        this.engine = builder.engine;
        this.transmission = builder.transmission;
        this.doors = builder.doors;
        this.color = builder.color;
    }

    @Override
    public String toString() {
        return "Car{" +
                "engine='" + engine + '\'' +
                ", transmission='" + transmission + '\'' +
                ", doors=" + doors +
                ", color='" + color + '\'' +
                '}';
    }

    // === Builder ===
    public static class CarBuilder {
        private String engine;
        private String transmission;
        private int doors;
        private String color;

        public CarBuilder setEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public CarBuilder setTransmission(String transmission) {
            this.transmission = transmission;
            return this;
        }

        public CarBuilder setDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public CarBuilder setColor(String color) {
            this.color = color;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}
