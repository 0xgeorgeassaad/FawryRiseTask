class Car {
  private static final int MAX_SPEED = 200;
  private static final int MIN_SPEED = 0;
  private static final int SPEED_STEP = 20;

  private Engine engine;

  void setEngine(Engine engine) {
    this.engine = engine;
  }

  public void start() {
    engine.start();
  }

  public void stop() {
    while (engine.getSpeed() > MIN_SPEED) {
      engine.decrease();
    }
    engine.stop();
  }

  public void accelerate() {
    if (engine.getSpeed() >= MAX_SPEED)
      return;
    int target = Math.min(engine.getSpeed() + SPEED_STEP, MAX_SPEED);
    while (engine.getSpeed() < target) {
      engine.increase();
    }
  }

  public void brake() {
    if (engine.getSpeed() <= MIN_SPEED)
      return;
    int target = Math.max(engine.getSpeed() - SPEED_STEP, MIN_SPEED);
    while (engine.getSpeed() > target) {
      engine.decrease();
    }
  }

  public int getSpeed() {
    return engine.getSpeed();
  }
}
