import java.util.Optional;
import java.util.function.Supplier; 
import java.util.function.Consumer;
public class OptionalMain {
    public static void main(String[] args) {
// Optional 클래스는 null 값을 처리하기 위한 컨테이너 객체이다
// null 값을 직접 다루는 대신 Optional 객체를 사용하여 null 안전성을 보장할 수 있다.
        String value = "Hello, World!";
        //String value = null;
        Optional<String> optionalValue = Optional.ofNullable(value);
        //Optional 객체가 null이 아닌 값을 포함하는지 확인
        if (optionalValue.isPresent()) {
            //값이 존재하면 값을 가져와서 사용
            System.out.println("Value: " + optionalValue.get());
        } else {
            //값이 존재하지 않으면 대체 값을 제공
            System.out.println("Value is not present.");
        }
        Optional<Integer> optionalAge = Optional.ofNullable(null);
        int age = optionalAge.orElseGet(() -> 0);
        System.out.println("Age: " + age);
        int age2 = optionalAge.orElse(25);
        System.out.println("Age2: " + age2);    
        //orElse 메서드를 사용하여 값이 없을 때 대체 값을 제공, 객체자체를 초기값으로 해주겠다.
        //orElseGet()는 Supplier를 인자로 받음 - 값이 없으면 기본값을 제공 ex)나이를 가져오는데 null이면 0을 가져옴 ,함수값으로 변경더 가능하게할때 사용
        
      int age3 = optionalAge.isPresent() ? optionalAge.get() : 30;
      System.out.println("Age3: " + age3);
        //ifPresent()는 안에 값이 있으면 값을 가져와서 람다식으로 처리 1회용
        //ifPresentOrElse()는 Consumer와 Runnable을 인자로 받음

        optionalAge.ifPresentOrElse(
            age4 -> System.out.println("Age4: " + age4),
            () -> System.out.println("Age4는 없습니다")
        );
        //orElseThrow()는 Supplier를 인자로 받음
        //값이 존재하면 값을 가져오고, 없으면 "Default Value"를 사용 
        //입맛에 맞는 예외를 만들어 사용할수있다.
        //거의 orElseThrow()를 사용
        int age4 = optionalAge.orElse(0);
        System.out.println("Age4: " + age4);
        int age5 = optionalAge.orElseThrow(() -> new IllegalArgumentException("Age is not present"));
        System.out.println("Age5: " + age5);
    }   
    
}
