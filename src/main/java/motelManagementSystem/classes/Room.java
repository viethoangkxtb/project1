package motelManagementSystem.classes;

public class Room {
    private int id;
    private String name;
    private String size;
    private String status;
    private int money;
    private int energy;
    private int water;
    private int extra;
    private int total;
    private String decription;

    public Room() {
    }

    public Room(int id, String name, String size, String status, int money, int energy, int water, int extra, int total, String decription) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.status = status;
        this.money = money;
        this.energy = energy;
        this.water = water;
        this.extra = extra;
        this.total = total;
        this.decription = decription;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDecription() {
        return decription;
    }

    public void setDecription(String decription) {
        this.decription = decription;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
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
