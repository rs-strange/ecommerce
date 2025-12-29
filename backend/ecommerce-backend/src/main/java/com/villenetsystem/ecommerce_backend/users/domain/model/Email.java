package com.villenetsystem.ecommerce_backend.users.domain.model;

import com.villenetsystem.ecommerce_backend.users.domain.exception.InvalidEmailException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;
import java.util.regex.Pattern;

public class Email {

    Logger logger = LoggerFactory.getLogger(Email.class);

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private final String value;

    public Email(String value){
        logger.info("Validating email ...");
        if(value == null || !EMAIL_PATTERN.matcher(value).matches()){
            throw new InvalidEmailException(value);
        }

        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(value);
    }
}

