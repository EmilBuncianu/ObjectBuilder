public class Main {
    public static void main(String[] args) {
        // Construim un calculator performant cu toate opțiunile
         Calculator gamingPC = new Calculator.Builder("Intel i9", 32)
                .setPlacaVideo(true)
                .setBluetooth(true)
                .build();

        // Construim un calculator simplu (office), folosind doar obligatoriile
        Calculator officePC = new Calculator.Builder("AMD Ryzen 3", 8)
                .build();

        System.out.println(gamingPC);
        System.out.println(officePC);

        //add another commit

}
