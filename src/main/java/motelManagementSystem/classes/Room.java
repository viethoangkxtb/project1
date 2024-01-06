package motelManagementSystem.classes;

public class Room {
    private int id;
    private String size;
    private String status;
    private int money;
    private int electric;
    private int water;
    private int extra;
    private int total;
    private String description;

    public Room() {
    }

    public Room(int id, String size, String status, int money, int electric, int water, int extra, int total, String description) {
        this.id = id;
        this.size = size;
        this.status = status;
        this.money = money;
        this.electric = electric;
        this.water = water;
        this.extra = extra;
        this.total = total;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getElectric() {
        return electric;
    }

    public void setElectric(int electric) {
        this.electric = electric;
    }

    public int getWater() {
        return water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public int getExtra() {
        return extra;
    }

    public void setExtra(int extra) {
        this.extra = extra;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
