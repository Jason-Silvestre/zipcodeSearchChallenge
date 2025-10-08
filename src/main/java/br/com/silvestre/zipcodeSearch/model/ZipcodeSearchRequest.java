package br.com.silvestre.zipcodeSearch.model;

import java.time.LocalDateTime;


public class ZipcodeSearchRequest {

    private String cep;

    private LocalDateTime requestTime;

    private String responseData;

    public ZipcodeSearchRequest() {}

    public ZipcodeSearchRequest(String cep, String responseData) {
        this.cep = cep;
        this.requestTime = LocalDateTime.now();
        this.responseData = responseData;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(LocalDateTime requestTime) {
        this.requestTime = requestTime;
    }

    public String getResponseData() {
        return responseData;
    }

    public void setResponseData(String responseData) {
        this.responseData = responseData;
    }
}
