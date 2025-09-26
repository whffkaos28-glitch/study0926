package homwork0926;

import java.util.Optional;

class P2_IsPresent_IfPresent {
    static String externalName(boolean asNull) {
        return asNull ? null : "Alice";
    }

    // (안티패턴 시연) isPresent + get 조합
    static String greet_BUGGY(Optional<String> nameOpt) {
        if (nameOpt.isPresent()) {
            return "Hello, " + nameOpt.get();
            // 과제 2
        }
        // (예상) 이 줄은 어떤 문제를 일으키는가?
        // nameOpt가 null 일때 get()을 쓰면 Exception이 발생한다.
        return "Hi, " + nameOpt.get();
    }

    // TODO: ifPresent 또는 ifPresentOrElse로 로그 처리 + 기본값 반환
    static void printGreet_SAFE(Optional<String> nameOpt) {
        // 요구:
        // 1) 값이 있으면 System.out.println("[LOG] greet " + name);
        // 2) 값이 없으면 System.out.println("[LOG] greet null");
        // TODO ...
        nameOpt.ifPresentOrElse(name -> System.out.println("[LOG] greet " + name),
            () -> System.out.println("[LOG] greet null"));
    }

    public static void main(String[] args) {
        System.out.println("== P2: isPresent vs ifPresent ==");
        Optional<String> nameNotNull = Optional.ofNullable(externalName(false)); 
        //ofNullable은 null이 될수있는 객체를 감싼다. null이되면 Optional.empty()를 반환
        Optional<String> nameNull = Optional.ofNullable(externalName(true));
        System.out.println("nameNotNull → " + greet_BUGGY(nameNotNull)); // (예상1: ...)
        try {
            System.out.println("nameNull → " + greet_BUGGY(nameNull)); // (예상2: ...)
        } catch (Exception e) {
            System.out.println("caught: " + e.getClass().getSimpleName()); // (예상3:...)
        }
        // SAFE 검증
        System.out.println("\n-- SAFE --");
        printGreet_SAFE(nameNotNull); // (예상4: ...)
        System.out.println("\n-- SAFE null --");
        printGreet_SAFE(nameNull); // (예상5: ...)
    }
}
/*
 * 과제2
 * nameOpt.ifPresentOrElse(name -> System.out.println("[LOG] greet " + name),
            () -> System.out.println("[LOG] greet null"));
 * 예상1: nameNotNull → Hello, Alice
 * 예상2: catch구문으로넘어감
 * 예상3: caught: NoSuchElementException
 * 예상4: [LOG] greet Alice
 * 예상5: [LOG] greet null
 *
 * null을 허용한 상태에서도 printGreet_SAFE 메서드에서 ifPresentOrElse를 사용하여 null을 안정적으로 핸들링할수있다.
 */