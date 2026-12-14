package examole.z1_shablon;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class Tests {
    private Valida valida;
    private UserForm u;

    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @BeforeEach
    void setUp() {
        valida = new Valida();
        u = new UserForm();

        u.setName("Арсений");
        u.setBday("20-01-2000");
        u.setEmail("a@a.a");
        u.setPhon("+7-999-888-77-44");
        u.setInn("123456789012");
        u.setPasp("4510123456");
    }

    @Test
    void t1_validAll() {
        Valida res = valida.validate(u);
        assertTrue(res.isValid());
    }

    @Test
    void t2_negative_name() {
        u.setName("Ars52");

        Valida res = valida.validate(u);
        assertFalse(!res.getErrs().containsKey("name"));
    }

    @Test
    void t3_negative_date(){
        u.setBday("01-01-2020");

        Valida res = valida.validate(u);
        assertFalse(!res.getErrs().containsKey("bday"));
    }

    @Test
    void t4_negative_email() {
        u.setEmail("ars@arsars");

        Valida res = valida.validate(u);
        assertFalse(!res.getErrs().containsKey("email"));
    }

    @Test
    void t5_negative_phone() {
        u.setPhon("8-099-999-99-99");

        Valida res = valida.validate(u);
        assertFalse(!res.getErrs().containsKey("phone"));
    }

    @Test
    void t6_positive_inn() {
        u.setInn("013456789652");

        Valida res = valida.validate(u);
        assertTrue(!res.getErrs().containsKey("inn"));
    }


}