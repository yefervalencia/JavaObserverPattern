package patron_comportamiento_observer;

public class MobileDisplay implements Observer {

    @Override
    public void update(String weather) {

        System.out.println("\u001B[32mMobileDisplay: Nueva actualización del clima -> " + weather + "\u001B[0m");

    }
}