package com.ram.fintech.mandate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = MandateConfiguration.class)
class PaymentMandateValidatorTest {
    @Autowired
    private PaymentMandateValidator validator;

    @Test
    void acceptsActiveMandateWithRequiredIdentifiers() {
        assertTrue(validator.validate(new PaymentMandate("M-1", "A-1", true)));
    }

    @Test
    void rejectsInactiveMandate() {
        assertFalse(validator.validate(new PaymentMandate("M-2", "A-2", false)));
    }
}
