# Car Factory – Java OOP Solution Takeaways

- **Engine owns speed**: Speed is stored, modified, and read exclusively through the `Engine` interface. `Car` and `HybridEngine` never track speed themselves.
- **Dependency injection**: `HybridEngine` receives its `GasEngine` and `ElectricEngine` instances via constructor, keeping construction logic in `CarFactory` and making the hybrid engine easily testable and swappable.
- **Strategy Pattern**: `Car` depends only on the `Engine` interface, never on a concrete engine, making runtime engine swaps trivial.
- **Factory Pattern**: Object creation is fully isolated in `CarFactory`, handling both car creation and engine replacement.
