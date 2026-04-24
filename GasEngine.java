
class GasEngine implements Engine {
  private int speed = 0;

  public void start() {
    System.out.println("[Gas]      Engine started");
  }

  public void stop() {
    speed = 0;
    System.out.println("[Gas]      Engine stopped");
  }

  public void increase() {
    speed++;
    System.out.println("[Gas]      Speed increased by 1, Current Speed: " + speed + " km/h");
  }

  public void decrease() {
    speed--;
    System.out.println("[Gas]      Speed decreased by 1, Current Speed: " + speed + " km/h");
  }

  public int getSpeed() {
    return speed;
  }
}
