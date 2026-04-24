public class Main {

  static void section(String title) {
    System.out.println("\n==============================");
    System.out.println(" " + title);
    System.out.println("==============================");
  }

  public static void main(String[] args) {

    // --- 1. Gas Car
    section("Gas Car");
    Car gasCar = CarFactory.createCar(EngineType.GAS);
    gasCar.start();
    gasCar.accelerate(); // 0 -> 20
    gasCar.accelerate(); // 20 -> 40
    gasCar.brake(); // 40 -> 20
    gasCar.stop(); // winds down to 0, then stops

    // --- 2. Electric Car
    section("Electric Car");
    Car electricCar = CarFactory.createCar(EngineType.ELECTRIC);
    electricCar.start();
    electricCar.accelerate(); // 0 -> 20
    electricCar.accelerate(); // 20 -> 40
    electricCar.stop();

    // --- 3. Hybrid Car - crossing the 50 km/h threshold
    section("Hybrid Car");
    Car hybridCar = CarFactory.createCar(EngineType.HYBRID);
    hybridCar.start();
    hybridCar.accelerate(); // 0 -> 20 (electric)
    hybridCar.accelerate(); // 20 -> 40 (electric)
    hybridCar.accelerate(); // 40 -> 60 (crosses 50 -> switches to gas)
    hybridCar.accelerate(); // 60 -> 80 (gas)
    hybridCar.brake(); // 80 -> 60 (gas)
    hybridCar.brake(); // 60 -> 40 (crosses 50 -> switches to electric)
    hybridCar.stop(); // winds down to 0, then stops

    // --- 4. Engine Swap
    section("Engine Swap (Gas → Electric)");
    Car swapCar = CarFactory.createCar(EngineType.GAS);
    swapCar.start();
    swapCar.accelerate(); // running on gas
    swapCar.stop();
    System.out.println("-- swapping to Electric --");
    CarFactory.installEngine(swapCar, EngineType.ELECTRIC);
    swapCar.start();
    swapCar.accelerate(); // now running on electric
    swapCar.stop();
  }
}
