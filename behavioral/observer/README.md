# Observer Pattern
Core idea: One object (Subject) notifies multiple other objects (Observers) automatically when its state changes. It’s basically a publish–subscribe mechanism.

### Example
Observer
```
                          ┌────────────────────────┐
                          │      <<interface>>     │
                          │        Observer        │
                          │────────────────────────│
                          │ + update(temp: float)  │
                          └───────────▲────────────┘
                                      │ implements
                 ┌────────────────────┴────────────────────┐
                 ▼                                         ▼
        ┌──────────────────────┐                 ┌──────────────────────┐
        │     PhoneDisplay     │                 │     TVDisplay        │
        │──────────────────────│                 │──────────────────────│
        │ + update(temp)       │                 │ + update(temp)       │
        └──────────────────────┘                 └──────────────────────┘
```
Subject
```
                          ┌────────────────────────┐
                          │      <<interface>>     │
                          │         Subject        │
                          │────────────────────────│
                          │ + attach(Observer)     │
                          │ + detach(Observer)     │
                          │ + notifyObservers()    │
                          └───────────▲────────────┘
                                      │ implements
                                      │
                          ┌───────────┴────────────┐
                          │     WeatherStation     │
                          │────────────────────────│
                          │ - observers: List      │
                          │ - temperature: float   │
                          │ + setTemperature()     │
                          │ + notifyObservers()    │ calls update() of each observer
                          └────────────────────────┘
```