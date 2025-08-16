package util;

public interface Acceptable {
    public final String CUS_ID_VALID = "^[CcGgKk]\\d{4}$";
    public final String NAME_VALID = "^.{2,25}$";
    public final String PHONE_VALID = "^(020|021|022|023|024|025|026|027|028|029|"
    + "032|033|034|035|036|037|038|039|"
    + "070|076|077|078|079|"
    + "081|082|083|084|085|086|088|089|"
    + "090|091|092|093|094|095|096|097|098|099)\\d{7}$";
    public final String INTEGER_VALID = "\\d+";
    public final String POSITIVE_INT_VALID = "^[1-9]\\d*";
    public final String DOUBLE_VALID = "^\\d+(\\.\\d+)?$";
    public final String POSITIVE_DOUBLE_VALID = "^[+]?(?:\\d*\\.\\d+|\\d+)$";
    public final String EMAIL_VALID = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    public final String DATE_VALID = "^\\d{2}/\\d{2}/\\d{4}$";

    public static boolean isValid(String data, String pattern){
        return data.matches(pattern);
    }
}
