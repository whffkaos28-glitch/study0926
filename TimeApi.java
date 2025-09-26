import java.sql.Date;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
public class TimeApi {
    
    public static void main(String[] args) {
        //자바 8부터 제공되는 새로운 날짜와 시간 API
        //java.time 패키지에 포함되어 있다
        //기존의 java.util.Date, java.util.Calendar 클래스보다 사용하기 편리하고 직관적이다
        //불변 객체(immutable object)로 설계되어 있어 스레드 안전하다(thread-safe)
        //날짜와 시간 계산, 포맷팅, 파싱 등의 기능을 제공한다

        Date date = new Date(   System.currentTimeMillis());
        System.out.println(date);
        //yyyy-MM-dd HH:mm:ss ->현지시간
        //yyyy-MM-dd HH:mm:ssZ ->UTC 기준 
        //yyyy-MM-dd HH:mm:ss+09 ->KST 기준(offset)
        //localDate, LocalTime, LocalDateTime, ZonedDateTime 등 다양한 클래스를 제공한다
        //zonedDateTime은 타임존(시간대)을 지원한다
        //offsetDateTime은 UTC 기준의 시간대를 지원한다
        //Instant는 타임스탬프(1970-01-01 00:00:00 UTC부터 경과된 시간)를 나타낸다
        //Period는 날짜 간격을 나타낸다
        //Duration은 시간 간격을 나타낸다
        //Utc-> Kst 9시간의 시차가 난다.
    
        //Instant는 타임스탬프를 나타낸다
        Instant instant = Instant.now();
        System.out.println("Instant: " + instant);

        //offsetDateTime은 UTC 기준의 시간대를 지원한다
        OffsetDateTime offsetDateTime = OffsetDateTime.now();
        System.out.println("OffsetDateTime: " + offsetDateTime);

        //ZonedDateTime 은 타임존(시간대)을 지원한다
        java.time.ZonedDateTime zonedDateTime = java.time.ZonedDateTime.now();
        System.out.println("ZonedDateTime: " + zonedDateTime);

        //Duration은 시간 간격을 나타낸다
        java.time.Duration duration = java.time.Duration.ofHours(1);    
        System.out.println("Duration: " + duration);
        

        //현재 날짜와 시간 가져오기
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        System.out.println("Current Date and Time: " + now);

        //특정 날짜와 시간 생성하기
        java.time.LocalDateTime specificDateTime = java.time.LocalDateTime.of(2023, 10, 5, 14, 30);
        System.out.println("Specific Date and Time: " + specificDateTime);

        //날짜와 시간 계산하기
        java.time.LocalDateTime futureDateTime = now.plusDays(5).plusHours(3);
        System.out.println("Future Date and Time: " + futureDateTime);

        //날짜 포맷팅하기
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDate = now.format(formatter);
        System.out.println("Formatted Date and Time: " + formattedDate);

        //날짜 파싱하기
        String dateString = "2023-10-05 14:30:00";
        java.time.LocalDateTime parsedDateTime = java.time.LocalDateTime.parse(dateString, formatter);
        System.out.println("Parsed Date and Time: " + parsedDateTime);
    }


}
