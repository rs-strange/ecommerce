package com.villenetsystem.ecommerce_backend.users.domain;

import com.villenetsystem.ecommerce_backend.users.domain.exception.InvalidEmailException;
import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import org.junit.jupiter.api.Test;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.INVALID_EMAIL;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmailTest {

    @Test
    void should_create_email_when_valid(){
        Email email = new Email("emailValid@domain.net");
        assertEquals("emailValid@domain.net", email.getValue());
    }

    @Test
    void should_throw_exception_when_email_is_invalid(){
        InvalidEmailException emailException = assertThrows(InvalidEmailException.class,
                () -> new Email("noValidEmailDomain.net"));

        assertEquals(INVALID_EMAIL.concat("noValidEmailDomain.net"), emailException.getMessage());
    }

}
