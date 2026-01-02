public class Bicycle {
    private Owner owner;

    public Bicycle() {
        owner = new Owner();
    }

    public Bicycle(String name,String num) {
        owner = new Owner(name, num);
    }

    public String getOwnerName() {
        return owner.getName();
    }

    public void setOwnerName(String name) {
        owner.setName(name);
    }
    public String getPhoneNo() {
        return owner.getPhoneNo();
    }

    public void setPhoneNo(String num) {
        owner.setPhoneNo(num);
    }
}