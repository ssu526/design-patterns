# Abstract Factory Pattern

Core idea: A factory of factories. Provide an interface for creating families of related objects without specifying their concrete classes.

### Structure
1. Abstract Products
2. Concrete Products
3. Abstract Facotry
4. Concrete Factories

### Simple Example
```
                        <<AbstractFactory>>
                            GUIFactory
                        -------------------
                        + createButton()
                        + createCheckbox()
                               ▲
            ┌──────────────────┴──────────────────┐
            │                                     │
        WindowsFactory                       MacFactory
    (returns concrete product)         (returns concrete product)
            │                                     │
    ┌───────┴────────┐                     ┌──────┴──────┐
    ▼               ▼                      ▼             ▼
WindowsButton  WindowsCheckbox         MacButton   MacCheckbox
```