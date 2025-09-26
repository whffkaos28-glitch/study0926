package homwork0926;

import java.util.Optional;

public class P3A_PickValue_Assignment {
    // (버그 유도) get 사용: 빈 Optional이면 예외가 난다.
    static String chooseByGet_BUGGY(Optional<String> opt) {
        // (예상1) opt가 비어 있을 때 어떤 일이 일어나는가?
        // NoSuchElementException
        return opt.get();
    }

    // orElse 연습: opt가 비어 있으면 "DEFAULT" 반환, 값이 있으면 그 값을 반환
    static String chooseByGet_SAFE(Optional<String> opt) {
        return opt.orElse("DEFAULT");
    }

    // orElse 연습: null 일 경우, fallback 값을 반환
    static String chooseByOrElse(Optional<String> opt, String fallback) {
        return opt.orElse(fallback);
    }

    // orElseGet 연습
    // null 일 경우, fallback 값을 반환
    static String chooseByOrElseGet(Optional<String> opt, String fallback) {
        return opt.orElseGet(() -> fallback);
    }

    // 과제 4
    public static void main(String[] args) {
        System.out.println("== P3A ASSIGNMENT: 값 넣기 실습 ==");
        Optional<String> valuePresent = Optional.of("VALUE");
        Optional<String> valueEmpty = Optional.empty();
        // 1) BUGGY: get()
        System.out.println("-- chooseByGet_BUGGY --");
        System.out.println("present → " + chooseByGet_BUGGY(valuePresent));// (예상1: ...)
        try {
            System.out.println("empty → " + chooseByGet_BUGGY(valueEmpty));// (예상2: ...)
        } catch (Exception e) {
            System.out.println("BUGGY caught: " + e.getClass().getSimpleName()); // (예상3: ...)
        }
        // 2) TODO: SAFE (get 대체)
        System.out.println("-- chooseByGet_SAFE --");
        System.out.println("present → " + chooseByGet_SAFE(valuePresent)); // (예상4: ...)
        System.out.println("empty → " + chooseByGet_SAFE(valueEmpty)); // (예상5: ...)
        // 3) orElse
        System.out.println("-- chooseByOrElse --");
        System.out.println("present → " + chooseByOrElse(valuePresent, "DEFAULT")); // (예상6: ...)
        System.out.println("empty → " + chooseByOrElse(valueEmpty, "DEFAULT")); // (예상7: ...)
        // 4) TODO: orElseGet
        System.out.println("-- chooseByOrElseGet --");
        System.out.println("present → " + chooseByOrElseGet(valuePresent, "DEFAULT")); // (예상8: ...)
        // 과제 5
        System.out.println("empty → " + chooseByOrElseGet(valueEmpty, "DEFAULT")); // (예상9: ...)
    }
}
/*
 * 과제4
 * 1. chooseByGet_BUGGY
 * 예상1: present →VALUE
 * 예상2: catch구문으로넘어감
 * 예상3: BUGGY caught: NoSuchElementException
 * 예상4: present →VALUE
 * 예상5: empty → DEFAULT
 * 예상6: present →VALUE
 * 예상7: empty → DEFAULT
 * 예상8: present →VALUE
 * 예상9: empty → DEFAULT
 * 
 */