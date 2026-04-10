package com.library.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ErrorResponse {
    private int status;
    private String message;
    private String uri;
    private long timestamp;

    public ErrorResponse(int status, String message, String uri) {
        this.status = status;
        this.message = message;
        this.uri = uri;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters and Setters
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getUri() { return uri; }
    public void setUri(String uri) { this.uri = uri; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}

