package models;

public class Contact {

    public Contact(String name, String email, int phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

        private String name;
        private String email;
        private int phone;

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public int getPhone() {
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
        public void setPhone(int phone) {
            this.phone = phone;
        }




}
