//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User utilizator1 = new User("Ana Popescu", "ana.popescu@example.com");

        Cheltuieli cheltuieli = new Cheltuieli();

        cheltuieli.adaugaHaine(200);
        cheltuieli.adaugaMasina(1200);
        cheltuieli.adaugaMancare(450);
        cheltuieli.adaugaIesitInOras(300);

        System.out.println("Utilizator: " + utilizator1);
        System.out.println("Email: " + utilizator1);

        System.out.println("Cheltuielile totale sunt: " + cheltuieli.totalCheltuieli() + " RON");
    }
}