/**
 * Project 4 - Calendar
 * <p>
 * This program creates a Calendar object to be used in Seller.java and Customer.java when creating/editing/deleting
 * Calendars as necessary
 *
 * @author Audrey Lupton, L33
 * @version November 5, 2023
 */
public class Calendar {
    private String title;       //Calendar title
    private String description; //Calendar description

    public Calendar(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
