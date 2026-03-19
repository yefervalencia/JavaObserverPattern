package patron_comportamiento_observer;

public class AlertSystem implements Observer {

    @Override
    public void update(String weather) {

        System.out.println("\u001B[31mAlertSystem: ALERTA DE CLIMA -> " + weather + "\u001B[0m");

    }
}