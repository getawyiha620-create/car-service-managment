public class Vehicle {
    private String name;
    private int currentspeed;
    private int currentdirection;

    public Vehicle(String name) {
        this.name = name;
        this.currentspeed = 0;
        this.currentdirection = 0;
    }

    public void steer(int direction) {
        this.currentdirection += direction;
        System.out.println("steer method called:" + currentdirection + " degrees");
    }

    public void move(int speed, int direction) {
        this.currentspeed = speed;
        this.currentdirection = direction;
        System.out.println("move method called: moving at " + currentspeed + " in direction: " + currentdirection);

    }

    public void stop() {
        this.currentspeed = 0;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCurrentspeed() {
        return currentspeed;
    }

    public void setCurrentspeed(int currentspeed) {
        this.currentspeed = currentspeed;
    }

    public int getCurrentdirection() {
        return currentdirection;
    }

    public void setCurrentdirection(int currentdirection) {
        this.currentdirection = currentdirection;
    }

}
