package com.re.hackathong.session2bai5.model;

public class WishHistory {
    private String endpoint;
    private String result;

    public WishHistory(String endpoint, String result) {
        this.endpoint = endpoint;
        this.result = result;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public String getResult() {
        return result;
    }
}