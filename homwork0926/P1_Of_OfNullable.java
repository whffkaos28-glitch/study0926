package homwork0926;

import java.util.Optional;
import java.util.function.Supplier;
import java.util.function.Consumer;
// Optional 클래스는 null 값을 처리하기 위한 컨테이너 객체이다

public class P1_Of_OfNullable {
    // 외부에서 들어온 값(널 가능)
    static String externalEmail(boolean asNull) {
        return asNull ? null : "user@example.com";
    }

    // (버그 유도) null일 때 of 사용 → NPE
    static Optional<String> wrapEmail_BUGGY(String email) {
        // (예상) email이 null이면 어떤 일이 발생?
        return Optional.of(email);
    }

    // TODO: null safe 버전 작성
    // ( null 발생 시, null이 아닌 다른 문자열로 변경하여 반환 )
    static Optional<String> wrapEmail_SAFE(String email) {
        // TODO: email이 null이면 "safe@example.com"으로 대체하여 Optional로 감싸 반환
        // hint : orElse 활용.
        return Optional.ofNullable(email).or(() -> Optional.of("safe@example.com"));

    }

    public static void main(String[] args) {
        System.out.println("== P1: of vs ofNullable ==");
        String notNullValue = externalEmail(false);
        String nullValue = externalEmail(true);
        // 과제 1

        System.out.println("notNullValue = " + notNullValue); // (예상1: ...)
        System.out.println("wrap notNullValue (BUGGY) = " + wrapEmail_BUGGY(notNullValue)); // (예상2: ...)
        try {
            System.out.println("wrap nullValue (BUGGY) = " + wrapEmail_BUGGY(nullValue)); // (예상3: ...)
        } catch (Exception e) {
            System.out.println("caught: " + e.getClass().getSimpleName()); // (예상4:...)
        }
        // TODO: NULL SAFE 버전으로 아래 출력이 기대대로 나오도록 구현
        System.out.println("wrap notNullValue (SAFE) = " + wrapEmail_SAFE(notNullValue)); // (예상5: ...)
        System.out.println("wrap nullValue (SAFE) = " + wrapEmail_SAFE(nullValue)); // (예상6: ...)
    }

}
/*
 *  1.return Optional.ofNullable(email).or(() -> Optional.of("safe@example.com"));
 * 과제 1 
 * 예상:1.Optional[user@example.com]
 * 예상:2.Optional[user@example.com]
 * 예상:3.catch구문으로넘어감
 * 예상:4.caught: NullPointerException
 * 예상:5.Optional[safe@example.com]
 * 예상:6.Optional[safe@example.com]
 * 
 * 옵셔널 객체를 사용할때는 null이 될수있는 객체를 감싸 Exception을 컨트롤 할수있게한다.
 * 
 */