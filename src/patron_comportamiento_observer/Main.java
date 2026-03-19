package patron_comportamiento_observer;

public class Main {

    public static void main(String[] args) {

        WeatherStation station = new WeatherStation();

        Observer mobile = new MobileDisplay();
        Observer computer = new ComputerDisplay();
        Observer alert = new AlertSystem();

        station.addObserver(mobile);
        station.addObserver(computer);
        station.addObserver(alert);

        station.setWeather("Soleado");
        station.setWeather("Lluvioso");
        station.setWeather("Tormenta");

    }
}