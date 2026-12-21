package models;

public class Contact {
    private String name;
    private String email;
    private String phone;


    //konstruktor med validering för namn, mejl, nummer
    public Contact(String name, String email, String phone) {
        String error = validateName(name);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        error = validateEmail(email);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        error = validatePhone(phone);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        this.name = name.trim();
        this.email = email.trim();
        this.phone = phone.trim();
    }


    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Namnet får inte vara tomt.";
        }
        return null;
    }

    public static String validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "E-postadressen måste innehålla ett @";
        }
        return null;
    }

    public static String validatePhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{7,15}")) {
            return "Telefonnumret måste innehålla 7-15 siffror.";
        }
        return null;
    }

    public String validate() {
        String error = validateName(name);
        if (error != null) {
            return error;
        }
        error = validateEmail(email);
        if (error != null) {
            return error;
        }
        error = validatePhone(phone);
        if (error != null) {
            return error;
        }
        return null;
    }

    //getters ger Main läsåtkomst till de privata fälten
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }


    //setters som tillåter ändringen av variablerna på deras villkor
    public void setName(String name) {
        if (!name.isBlank()) {
            this.name = name;
        }
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    //ersätter en metod från en överklass, extra säkerhet från fel
    @Override
    public String toString() {
        return name + ", " + email + ", " + phone;
    }


}
