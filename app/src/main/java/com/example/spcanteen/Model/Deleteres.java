package com.example.spcanteen.Model;

public class Deleteres {
    private String status;  // Holds "success" or "failure"
    private String message; // Holds the response message, e.g., "Product deleted successfully"

    // Getter and Setter for status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Getter and Setter for message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
