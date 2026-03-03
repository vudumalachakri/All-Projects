package pack1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.*;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws Exception{
        /*
        LocalDate localdate = LocalDate.now();
        System.out.println(localdate);
        LocalTime localtime = LocalTime.now();
        System.out.println(localtime);
        LocalDateTime localdatetime = LocalDateTime.now();
        System.out.println(localdatetime);
         */
/*
        LocalDate mfg = LocalDate.of(2025,05,26);

        LocalDate exp = LocalDate.of(2027,06,12);
        Period period = Period.between(mfg,exp);
        System.out.println(period.getYears());
        System.out.println(period.getMonths());
        System.out.println(period.getDays());

 */

        /*
        long days = ChronoUnit.DAYS.between(mfg,exp);
        System.out.println("The Days Between"+ mfg + "and" + exp + "is" +  days);
         */
        /*
        long months = ChronoUnit.MONTHS.between(mfg,exp);
        System.out.println("The Months Between " + mfg + "and" + exp + "is" +months);
        long weeks = ChronoUnit.WEEKS.between(mfg,exp);
        System.out.println("The Weeks Between " + mfg + "and" + exp + "is" + weeks);
        long years = ChronoUnit.YEARS.between(mfg,exp);
        System.out.println("The years between "+ mfg + "and" + exp + "is "+ years );

         */
        /*
        LocalDate newmfg = mfg.plusDays(5);
        System.out.println(newmfg);
        LocalDate date2 = mfg.plusWeeks(2);
        System.out.println(date2);
         */
       // ZonedDateTime zoneddatetime=ZonedDateTime.now();
        //System.out.println(zoneddatetime);
       // ZonedDateTime newYorkZonedDateTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        //System.out.println(newYorkZonedDateTime);
       // Set<String> avalilableZoneId = ZoneId.getAvailableZoneIds();
        //avalilableZoneId.stream().sorted().forEach(System.out::println);
        /*
        String str = "Java8 has more features";
        byte[] bytes = str.getBytes();
        Base64.Encoder encoder = Base64.getEncoder();
        String encoded = encoder.encodeToString(bytes);
        System.out.println(encoded);
        System.out.println("========================================");
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] decoded = decoder.decode(encoded);
        String decodedString = new String(decoded);
        System.out.println(decodedString);

         */
        /*
        String imagepath ="C:\\Users\\vudum\\Downloads\\volvo.jpeg";
        FileInputStream fis = new FileInputStream(imagepath);
        byte[] bytes = new byte[(int)  imagepath.length()];
        fis.read(bytes);
        fis.close();
        Base64.Encoder encoder = Base64.getEncoder();
        String encoded = encoder.encodeToString(bytes);
        System.out.println(encoded);
        System.out.println("==========================================");
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] b = decoder.decode(encoded);
        String imagepath2 = "C:\\Users\\vudum\\Downloads\\volvo2.jpeg";
        FileOutputStream fos = new FileOutputStream(imagepath2);
        fos.write(b);
        fos.close();
         */









    }
}
