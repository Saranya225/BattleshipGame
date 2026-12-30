
public class Ship {

    private String shipName;
    private int size;
    private int hitCount;

    public Ship(String shipName, int size) {
        this.shipName = shipName;
        this.size = size;
        this.hitCount = 0;
    }

    public void takeHit() {
        hitCount++;
    }

    public boolean isSunk() {
        return hitCount >= size;
    }

    public String getShipName() {
        return shipName;
    }

    public int getSize() {
        return size;
    }
}
