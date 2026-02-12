package models;

public class VoiceCommand {

    private int id;
    private int userId;
    private String recognizedText;
    private String action;
    private String createdAt;

    // Default constructor
    public VoiceCommand() {
    }

    // Constructor without ID (for insert)
    public VoiceCommand(int userId, String recognizedText, String action, String createdAt) {
        this.userId = userId;
        this.recognizedText = recognizedText;
        this.action = action;
        this.createdAt = createdAt;
    }

    // Constructor with ID (for select from DB)
    public VoiceCommand(int id, int userId, String recognizedText, String action, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.recognizedText = recognizedText;
        this.action = action;
        this.createdAt = createdAt;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }


    public String getRecognizedText() {
        return recognizedText;
    }

    public void setRecognizedText(String recognizedText) {
        this.recognizedText = recognizedText;
    }


    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }


    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "VoiceCommand{" +
                "id=" + id +
                ", userId=" + userId +
                ", recognizedText='" + recognizedText + '\'' +
                ", action='" + action + '\'' +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
