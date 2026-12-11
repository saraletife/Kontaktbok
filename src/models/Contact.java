package models;

public class Contact {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    public Contact(String firstName, String lastName, String email, String phoneNumber) {

        String error = validateName(firstName);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        error = validateName(lastName);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        error = validateEmail(email);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        error = validatePhoneNumber(phoneNumber);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Namnet får inte vara tomt.";
        }
        return null;
    }

    public static String validateEmail(String email) {
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return "Ange en giltig e-postadress.";
        }
        return null;
    }

    public static String validatePhoneNumber(String phoneNumber) {
        if (!phoneNumber.matches("^(?:\\+46|0046|0)[1-9]\\d{6,9}$")) {
            return "Ange ett telefonnummer.";
        }
        return null;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isEmpty()) {
            return;
        }


        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isEmpty()) {
            return;
        }
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        if (email == null || email.isEmpty()) {
            return;
        }

        String error = validateEmail(email);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    //skriv ut objektet
    public String toString() {
        return firstName + " " + lastName + " " + phoneNumber + " " + email;
    }
}
