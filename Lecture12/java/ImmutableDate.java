import java.time.*;
public class ImmutableDate {

    public static void main(String[] args)  {
        LocalDate dateOfAdmission = LocalDate.of(2023, Month.SEPTEMBER, 1);
        LocalDate updatedDate = dateOfAdmission.withYear(2024);
        System.out.println(updatedDate);
        System.out.println("Original: " + dateOfAdmission);
    }
}
