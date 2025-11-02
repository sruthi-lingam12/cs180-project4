import java.util.ArrayList;
import java.util.Calendar;

/**
 * Project 4 - Stores
 * <p>
 * This program initializes store attributes: calendarList and name. Both attributes are paired with a getter and
 * setter method, as well as a constructor for the class.
 *
 * @author Sruthi Lingam
 * @version November 12, 2023
 */

public class Stores {
    private ArrayList<Calendar> calendarList;
    private String name;

    public Stores(ArrayList<Calendar> calendarList, String name) {
        this.calendarList = calendarList;
        this.name = name;
    }

    //getter methods
    public ArrayList<Calendar> getCalendarList() {
        return calendarList;
    }

    public String getName() {
        return name;
    }

    //setter methods
    public void setCalendarList(ArrayList<Calendar> calendarList) {
        this.calendarList = calendarList;
    }

    public void setName(String name) {
        this.name = name;
    }
}
