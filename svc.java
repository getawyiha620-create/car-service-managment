public class Svc extends Car {
    public Svc(String name, String type, boolean isManual) {
        super(name, 4, "svc", 5, 6, isManual);
    }

    public void accelerate(int rate) {
        int newSpeed = getCurrentspeed() + rate;

        if (newSpeed == 0) {
            stop();
            changeGears(1);
        } else if (newSpeed > 0 && newSpeed <= 10) {
            changeGears(1);
        } else if (newSpeed > 10 && newSpeed <= 20) {
            changeGears(2);
        } else if (newSpeed > 20 && newSpeed <= 30) {
            changeGears(3);
        } else if (newSpeed > 30 && newSpeed <= 40) {
            changeGears(4);
        } else if (newSpeed > 40 && newSpeed <= 50) {
            changeGears(5);
        } else {
            changeGears(6);
        }

        if (newSpeed > 0) {
            changeSpeed(newSpeed, getCurrentdirection());
        }
    }

}
