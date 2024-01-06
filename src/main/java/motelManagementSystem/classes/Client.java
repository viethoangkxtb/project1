package motelManagementSystem.classes;

public class Client {
    private int clientID;
    private String name;
    private String CCCD;
    private String phone;
    private String address;

    public Client() {
    }

    public Client(int clientID, String name, String CCCD, String phone, String address) {
        this.clientID = clientID;
        this.name = name;
        this.CCCD = CCCD;
        this.phone = phone;
        this.address = address;
    }

    public Client(String name, String CCCD, String phone, String address) {
        this.name = name;
        this.CCCD = CCCD;
        this.phone = phone;
        this.address = address;
    }

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCCCD() {
        return CCCD;
    }

    public void setCCCD(String CCCD) {
        this.CCCD = CCCD;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void getAddress(String address) {
        this.address = address;
    }
}
