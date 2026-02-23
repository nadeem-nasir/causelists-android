package com.causelist.pak.causelistapp.Rest;

/**
 * Created by Mubashir a on 4/19/2018.
 */

    public  class APIError {

        private int statusCode;
        private String message;

        public APIError() {
        }

        public int status() {
            return statusCode;
        }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String message() {
            return message;
        }
    }

