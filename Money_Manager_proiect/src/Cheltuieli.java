public class Cheltuieli {
    private double haine;
    private double masina;
    private double mancare;
    private double iesitInOras;

    public Cheltuieli() {
        this.haine = 0;
        this.masina = 0;
        this.mancare = 0;
        this.iesitInOras = 0;
    }


    public void adaugaHaine(double suma) {
        this.haine += suma;
    }

    public void adaugaMasina(double suma) {
        this.masina += suma;
    }

    public void adaugaMancare(double suma) {
        this.mancare += suma;
    }

    public void adaugaIesitInOras(double suma) {
        this.iesitInOras += suma;
    }

    public double totalCheltuieli() {
        return haine + masina + mancare + iesitInOras;
    }

}
