# Template Method Pattern
Core idea: Template Method = fixed process + customizable steps. You control the overall flow, but subclasses fill in the details.

### The Problem
Without template method, you often get duplicate code:
```
makeTea() {
    boilWater();
    addTeaLeaves();
    pour();
}

makeCoffee() {
    boilWater();
    addCoffee();
    pour();
}
```
Repeated logic, inconsistent process, hard to maintain

### Strucutre
```
            Abstract Class
        -----------------------
        | templateMethod()    |
        | step1()             |
        | step2()             |
        | step3()             |
        -----------------------
                    ▲
        ------------------------
        |                      |
    TeaMaker               CoffeeMaker
    (override steps)       (override steps)
 ```