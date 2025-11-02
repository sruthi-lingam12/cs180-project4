import java.util.ArrayList;
import java.util.Calendar;

/**
 * Project 4 - Hotel
 * <p>
 * This program extends the Stores class and initializes hotel attributes: storeList and name. The remaining attributes
 * are inherited from the Stores class. Each attribute is paired with a getter and setter method.
 *
 * @author Sruthi Lingam
 * @version November 12, 2023
 */

public class Hotel extends Stores {
    private ArrayList<Stores> storeList;
    private String name;

    public Hotel(ArrayList<Calendar> calendarList, ArrayList<Stores> storeList, String name) {
        super(calendarList, name);
        this.storeList = storeList;
        this.name = name;
    }

    public ArrayList<Stores> getStoreList() {
        return storeList;
    }

    public String getName() {
        return name;
    }

    public void setStoreList(ArrayList<Stores> storeList) {
        this.storeList = storeList;
    }

    public void setName(String name) {
        this.name = name;
    }
}
