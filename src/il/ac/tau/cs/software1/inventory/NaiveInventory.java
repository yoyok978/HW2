package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

    private static final int INITIAL_CAPACITY = 100;


    Collectible[] invArr;
    int itemCount;

    public NaiveInventory() {
        invArr = new Collectible[INITIAL_CAPACITY];
        itemCount = 0;
    }

    @Override
    public void collect(Collectible collectible) {
        if (invArr.length == itemCount) {
            Collectible[] newInv = new Collectible[2 * invArr.length];
            for (int i = 0; i < invArr.length; i++) {
                newInv[i] = invArr[i];
            }
            invArr = newInv;
        }

        itemCount++;
        invArr[itemCount - 1] = collectible;
    }

    @Override
    public float getTotalWeight() {
        float totalWeight = 0f;
        for (Collectible col : invArr) {
            if (col != null)
                totalWeight += col.getWeight();
        }
        return totalWeight;
    }

    @Override
    public int getCurrentCount() {
        return itemCount;
    }

    // Returns the array of Collectibles that is stored in the field of this class
    public Collectible[] getCollArr() {
        return invArr;
    }
}
