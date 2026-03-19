package patron_comportamiento_observer;

public class ComputerDisplay implements Observer {

    @Override
    public void update(String weather) {

        System.out.println("\u001B[34mComputerDisplay: Actualización recibida -> " + weather + "\u001B[0m");

    }
}