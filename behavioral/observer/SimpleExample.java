package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class SimpleExample {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        Observer phone = new PhoneDisplay();
        weatherStation.attach(phone);

        weatherStation.setTemperature(25.5f);
        weatherStation.setTemperature(30.0f);
    }
}

// Observer interface
interface Observer {
    void update(float temperature);
}

// Subject interface
interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}

// ConcreteSubject(Weather station)
class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float temperature;

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for(Observer observer: observers) {
            observer.update(temperature);
        }
    }

    public void setTemperature(float temperature){
        this.temperature = temperature;
        notifyObservers();
    }
}

// ConcreteObserver
class PhoneDisplay implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("Temperature updated to: " + temperature);
    }
}