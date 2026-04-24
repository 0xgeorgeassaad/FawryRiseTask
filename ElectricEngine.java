class ElectricEngine implements Engine {
  private int speed = 0;

  public void start() {
    System.out.println("[Electric] Motor started");
  }

  public void stop() {
    speed = 0;
    System.out.println("[Electric] Motor stopped");
  }

  public void increase() {
    speed++;
    System.out.println("[Electric] Speed increased by 1, Current Speed: " + speed + " km/h");
  }

  public void decrease() {
    speed--;
    System.out.println("[Electric] Speed decreased by 1, Current Speed: " + speed + " km/h");
  }

  public int getSpeed() {
    return speed;
  }
}
