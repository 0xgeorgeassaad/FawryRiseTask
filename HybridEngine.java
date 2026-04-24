
class HybridEngine implements Engine {
  private static final int SWITCH_THRESHOLD = 50;
  private final GasEngine gasEngine;
  private final ElectricEngine electricEngine;
  private Engine operatingEngine;

  // dependency injection of engines
  public HybridEngine(GasEngine gasEngine, ElectricEngine electricEngine) {
    this.gasEngine = gasEngine;
    this.electricEngine = electricEngine;
  }

  public void start() {
    operatingEngine = electricEngine;
    electricEngine.start();
  }

  public void stop() {
    operatingEngine.stop();
  }

  public void increase() {
    operatingEngine.increase();
    checkAndSwitch();
  }

  public void decrease() {
    operatingEngine.decrease();
    checkAndSwitch();
  }

  public int getSpeed() {
    return operatingEngine.getSpeed(); // reads from whoever is active
  }

  private void checkAndSwitch() {
    int speed = operatingEngine.getSpeed();
    if (speed > SWITCH_THRESHOLD && operatingEngine == electricEngine) {
      electricEngine.stop();
      operatingEngine = gasEngine;
      syncSpeed(speed); // bring gas up to current speed
    } else if (speed <= SWITCH_THRESHOLD && operatingEngine == gasEngine) {
      gasEngine.stop();
      operatingEngine = electricEngine;
      syncSpeed(speed); // bring electric up to current speed
    }
  }

  // when switching, the other engine is idle, so we need to ramp up its speed.
  private void syncSpeed(int targetSpeed) {
    operatingEngine.start();
    while (operatingEngine.getSpeed() < targetSpeed) {
      operatingEngine.increase();
    }
  }
}
