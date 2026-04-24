interface Engine {
  void start();

  void stop();

  void increase(); // step speed up by 1 km/h

  void decrease(); // step speed down by 1 km/h

  // only Engine owns the speed,
  // and every other class reads from to prevent sync issues.
  int getSpeed();
}
