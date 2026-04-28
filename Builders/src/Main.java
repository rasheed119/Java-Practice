
class User{
    private String name;
    private String email;
    private int age;
    private String phoneNo;
    private String address;

    private User(Builder b){
        this.name = b.name;
        this.age = b.age;
        this.email = b.email;
        this.phoneNo = b.phoneNo;
        this.address = b.address;
    }

    public static class Builder{
        private String name;
        private String email;
        private int age;
        private String phoneNo;
        private String address;

        // required fields in constructor
        public Builder(String name, String email, int age) {
            this.name = name;
            this.email = email;
            this.age = age;
        }

        public Builder setPhoneNo(String phoneNo){
            this.phoneNo = phoneNo;
            return this;
        }

        public Builder setAddress(String address){
            this.address = address;
            return this;
        }

        public User build(){
            return new User(this);
        }
    }
}


public class Main {
    public static void main(String[] args) {
        User user_1 = new User.Builder("Abdur Rasheed","abc@gmail.com",99)
                .setAddress("Chennai")
                .setPhoneNo("1234567890")
                .build();

        User user_2 = new User.Builder("Sathish","abc1@gmail.com", 99)
                .setAddress("Chennai")
                .setPhoneNo("1234567890")
                .build();
    }
}