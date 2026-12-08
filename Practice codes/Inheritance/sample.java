class ElectronicDevice {
    void powerOn() {
        System.out.println("Device is on...");
    }
}

class Smartphone extends ElectronicDevice {
    void takePhoto() {
        System.out.println("Smartphone captured a photo");
    }
}

public class sample {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone();
        phone.powerOn();
        phone.takePhoto();
    }
}
