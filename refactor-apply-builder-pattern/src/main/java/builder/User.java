package builder;

public class User {

    private String name;
    private String email;

    private int age;
    private String phone;
    private String address;
    private String company;
    private boolean active;

   
    private User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.phone = builder.phone;
        this.address = builder.address;
        this.company = builder.company;
        this.active = builder.active;
    }

    public static class Builder {

        private String name;
        private String email;

        private int age;
        private String phone;
        private String address;
        private String company;
        private boolean active = true;

        public Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder company(String company) {
            this.company = company;
            return this;
        }

        public Builder active(boolean active) {
            this.active = active;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getCompany() { return company; }
    public boolean isActive() { return active; }

}