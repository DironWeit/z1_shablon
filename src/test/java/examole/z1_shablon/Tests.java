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
    }

    private void fillValid() {
        u.setName("Арсений");
        u.setBday("20-01-2000");
        u.setEmail("a@a.a");
        u.setPhon("+7-999-888-77-44");
        u.setInn("123456789012");
        u.setPasp("4510123456");
    }

    @Test
    void t1_validAll() {
        fillValid();
        assertTrue(valida.validate(u).isValid());
    }



    @Test
    void t2_validExactly16YearsOld() {
        fillValid();
        u.setBday(LocalDate.now().minusYears(16).format(F));
        assertTrue(valida.validate(u).isValid());
    }

    @Test
    void t3_validInnStartingWithZero() {
        fillValid();
        u.setInn("012345678901"); // начинается с 0, но не с 00 → валидно
        u.setPasp("0123456789");
        assertTrue(valida.validate(u).isValid());
    }

    @Test
    void t4_invalidPhone() {
        fillValid();
        u.setPhon("89998887766"); // без +7 и дефисов
        Valida res = valida.validate(u);
        assertFalse(res.isValid());
    }

    @Test
    void t5_invalidName() {
        fillValid();
        u.setName("Иван123");
        Valida res = valida.validate(u);
        assertFalse(res.isValid());
    }

    @Test
    void t6_invalidEmail() {
        fillValid();
        u.setEmail("not-an-email");
        Valida res = valida.validate(u);
        assertFalse(res.isValid());
    }


}