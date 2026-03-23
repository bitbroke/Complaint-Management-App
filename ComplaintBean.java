import java.io.Serializable;

/**
 * 1. Core Architecture (OOP & JavaBeans)
 * ComplaintBean adheres strictly to the JavaBean component model.
 * It encapsulates properties and implements java.io.Serializable for saving to a file.
 */
public class ComplaintBean implements Serializable {
    // Required for Serializable
    private static final long serialVersionUID = 1L;
    
    // Encapsulated properties
    private String complaintId;
    private String title;
    private String description;
    private String category; // e.g., General, Hostel, Electronics/Vitronix Lab
    private String status;
    private int upvoteCount;
    
    // Default no-argument constructor required by JavaBeans standard
    public ComplaintBean() {
    }
    
    // Parameterized constructor for convenience
    public ComplaintBean(String complaintId, String title, String description, String category, String status, int upvoteCount) {
        this.complaintId = complaintId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
        this.upvoteCount = upvoteCount;
    }

    // Property Getter and Setter methods
    public String getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getUpvoteCount() {
        return upvoteCount;
    }

    public void setUpvoteCount(int upvoteCount) {
        this.upvoteCount = upvoteCount;
    }
}
