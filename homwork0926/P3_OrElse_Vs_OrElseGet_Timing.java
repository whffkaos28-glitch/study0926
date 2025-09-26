package homwork0926;

import java.util.Optional;
import java.util.function.Supplier;

public class P3_OrElse_Vs_OrElseGet_Timing {
    public static void main(String[] args) {
        System.out.println("== orElse vs orElseGet: 평가 시점 비교 ==");
        Optional<String> present = Optional.of("VALUE");
        Optional<String> empty = Optional.empty();
        // 기본값 생성기: 호출될 때만 로그 출력
        //Supplier는 값을 제공할때 사용하는 객체
        //람다식으로 표현가능
        //매번호출시 어떤값을 만들어내거나 제공하는 객체
        Supplier<String> makeDefault = () -> {
            System.out.println("makeDefault.get() 호출됨");
            return "DEFAULT";
        };
        // A. orElse: 인자를 '먼저' 만들어서 넘김
        System.out.println("-- orElse --");
        System.out.println("present → " + present.orElse(makeDefault.get())); // (예상1: 호출 여부/결과?)
        System.out.println("empty → " + empty.orElse(makeDefault.get())); // (예상2: 호출 여부/결과?)
        // B. orElseGet: 필요할 때만 Supplier 실행
        System.out.println("-- orElseGet --");
        System.out.println("present → " + present.orElseGet(makeDefault)); // (예상3: 호출 여부/결과?)
        // 과제 6
        System.out.println("empty → " + empty.orElseGet(makeDefault)); // (예상4: 호출 여부/결과?)
    }

}
/*
 * 예상1: present → VALUE makeDefault.get() 호출됨
 * 예상2: empty → DEFAULT makeDefault.get() 호출됨
 * 예상3: present → VALUE makeDefault.get() 호출안됨
 * 예상4: empty → DEFAULT makeDefault.get() 호출됨
 * 
    orElse는 기본값을 미리 만들어서 넘기기 때문에 값이 있든 없든 호출된다.
    orElseGet은 값이 없을 때만 Supplier가 호출되어 기본값을 생성한다.
 */