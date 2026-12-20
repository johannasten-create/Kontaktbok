package models;

public class Contact  {
    private String name;
    private String email;
    private String phone;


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


    public static String validateName (String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Namnet får inte vara tomt.";
        }
        return null;
    }

    public static String validateEmail (String email) {
        if (email == null || !email.contains("@")) {
            return "Epostadressen måste innehålla ett @";
        }
        return null;
    }

    public static String validatePhone (String phone) {
        if (phone == null || !phone.matches("[0-9]{7,15}")) {
            return "Telefonnumret får endast innehålla 7-15 siffror.";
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

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        if (!name.isBlank()) {
            this.name = name;
        }
    }

    //lägg till kontroll
    public void setEmail(String email) {
        this.email = email;
    }

    //lägg till kontroll
    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return name + ", " + email + ", " + phone;
    }



}
