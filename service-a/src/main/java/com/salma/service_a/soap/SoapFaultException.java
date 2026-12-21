
package com.salma.service_a.soap;

public class SoapFaultException extends RuntimeException {

    public SoapFaultException(String message) {
        super(message);
    }
}