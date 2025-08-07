public class Contact {
    private String phoneNumber;
    private String name;
    private String email;

    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getName() {
        return name;
    }

    public String getEmail() {
         return email;
    }

    public void setName(String name) {
            this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String toString() {
        return "Phone{ " + " Tên = "  + name  + " , Số điện thoại = " + phoneNumber + ", email = " + email + '}';
    }
}
