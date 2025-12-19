public class Calculator {
    // Parametrii obiectului
    private String procesor; // obligatoriu
    private int ram;        // obligatoriu
    private boolean arePlacaVideo; // optional
    private boolean areBluetooth;  // optional

    // Constructorul este PRIVAT: doar Builder-ul îl poate apela
    private Calculator(Builder builder) {
        this.procesor = builder.procesor;
        this.ram = builder.ram;
        this.arePlacaVideo = builder.arePlacaVideo;
        this.areBluetooth = builder.areBluetooth;
    }

    @Override
    public String toString() {
        return "Calculator: " + procesor + ", RAM: " + ram + "GB" +
                ", Video: " + arePlacaVideo + ", Bluetooth: " + areBluetooth;
    }

    // Clasa Builder (de regulă statică și în interiorul clasei principale)
    public static class Builder {
        private String procesor;
        private int ram;
        private boolean arePlacaVideo = false; // valori default
         private boolean areBluetooth = false;

        // Constructor pentru parametrii obligatorii
        public Builder(String procesor, int ram) {
            this.procesor = procesor;
            this.ram = ram;
        }
// add 2 comments
        // Metode pentru parametrii opționali (returnează "this" pentru chaining)
        public Builder setPlacaVideo(boolean arePlacaVideo) {
            this.arePlacaVideo = arePlacaVideo;
            return this;
        }

        public Builder setBluetooth(boolean areBluetooth) {
            this.areBluetooth = areBluetooth;
            return this;
        }

        // Metoda care asamblează obiectul final
        public Calculator build() {
            return new Calculator(this);
        }
    }
}
