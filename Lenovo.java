class Lenovo implements Laptop {

    private int volume = 50;
    private boolean isPowerOn;

    public void powerOn() {
        isPowerOn = true;
        System.out.println("Lenovo menyala...");
    }

    public void powerOff() {
        isPowerOn = false;
        System.out.println("Lenovo mati...");
    }

    public void volumeUp() {
        if (isPowerOn) {
            volume++;
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Nyalakan dulu!");
        }
    }

    public void volumeDown() {
        if (isPowerOn) {
            volume--;
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Nyalakan dulu!");
        }
    }
}