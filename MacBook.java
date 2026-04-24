class MacBook implements Laptop {

    private int volume = 50;
    private boolean isPowerOn;

    public void powerOn() {
        isPowerOn = true;
        System.out.println("MacBook menyala...");
    }

    public void powerOff() {
        isPowerOn = false;
        System.out.println("MacBook mati...");
    }

    public void volumeUp() {
        if (isPowerOn) {
            volume += 5;
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Nyalakan dulu!");
        }
    }

    public void volumeDown() {
        if (isPowerOn) {
            volume -= 5;
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Nyalakan dulu!");
        }
    }
}