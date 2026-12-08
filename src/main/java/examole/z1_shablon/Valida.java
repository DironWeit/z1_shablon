package examole.z1_shablon;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class Valida {
    private static final Pattern NAME_PATTERN = Pattern.compile("^[А-Яа-яA-Za-z\\s]{1,40}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z]+@[A-Za-z]+.[A-Za-z]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+7-[1-9]\\d{2}-\\d{3}-\\d{2}-\\d{2}$");
    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{2}-\\d{2}-\\d{4}$");
    private static final DateTimeFormatter BDAY_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final Pattern INN_PATTERN = Pattern.compile("^(?!00)\\d{12}$");
    private static final Pattern PASP_PATTERN = Pattern.compile("^(?!00)\\d{10}$");



    public Valida validate(UserForm f) {
        Valida rres = new Valida();

        if (!PHONE_PATTERN.matcher(f.getPhon()).matches()) {
            rres.addErr("phone","Телейфон не корректный");
        }
        if (!NAME_PATTERN.matcher(f.getName()).matches()) {
            rres.addErr("name","Имя неверно");
        }
        if (!EMAIL_PATTERN.matcher(f.getEmail()).matches() && f.getEmail().length() < 16) {
            rres.addErr("email","Не корректный Email");
        }
        if (!INN_PATTERN.matcher(f.getInn()).matches()) {
            rres.addErr("inn","Проблема с ИНН");
        }
        if (!PASP_PATTERN.matcher(f.getPasp()).matches()) {
            rres.addErr("pasp","Проблема с паспортом");
        }

        //проверка даты (тратит много время, мало баллов)
        LocalDate bbday = LocalDate.parse(f.getBday(),BDAY_FORMAT);
        LocalDate today = LocalDate.now();
        int age = Period.between(bbday, today).getYears();
        if (!DATE_PATTERN.matcher(f.getBday()).matches()) {
            rres.addErr("bday","Вормат даты должен быть 01-01-2001");

        } else if (age < 16) {
            rres.addErr("bday","Не старше 16 лет");
        }
        // конец проверки даты

        return rres;
    }



    private final Map<String, String> errs = new LinkedHashMap<>();
    public void addErr(String filName, String errMes) {
        errs.put(filName, errMes);
    }
    public boolean isValid() {
        return errs.isEmpty();
    }
    public Map<String, String> getErrs(){
        return errs;
    }

}
