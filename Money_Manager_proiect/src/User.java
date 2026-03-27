public class User {
    private String nume;
    private String email;

    public User(String nume, String email) {
        this.nume = nume;
        this.email = email;
    }

    public String getName() {
        return nume;
    }

    public String getEmail() {
        return email;
    }

}