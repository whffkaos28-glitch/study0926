package lambda;

public class LambdaMain {
    public static void main(String[] args) {
        //람다식
        //익명 함수
        //함수형 프로그래밍
        //자바 8부터 지원
        //메서드의 매개변수로 전달 가능
        //컬렉션 프레임워크와 함께 사용 가능
        //코드가 간결해짐
        //예시: Runnable 인터페이스를 람다식으로 구현
        //람다식은 익명함수라고 정의된다.
        //익명함수란 말그대로 함수의 이름이 없는 함수
        //일급객체 (first-class citizen)라는 특징을 가지고잇다.
        //일급 객체란 함수를 변수에 할당할 수 있고, 함수의 매개변수로 전달할 수 있으며, 함수의 반환값으로 사용할 수 있는 객체를 말한다.
        //자바에서는 함수가 일급 객체가 아니기 때문에, 람다식을 사용하여 함수를 일급 객체처럼 다룰 수 있다.
        //파라미터로 전달 및 변수에 대입하기 같은 연산들이 가능
        //기본 생김새 ()->{}
        //순수함수 - 입력값이 같으면 출력값이 같다;
        //순수함수 - 일급시민 :(FP 함수형 프로그래밍)함수를 변수에 할당할 수 있다

        //람다식의 강점과 단점
        //강점: 코드가 간결해지고 가독성이 높아짐
        //함수를 값으로 다룰 수 있어 유연한 프로그래밍이 가능
        //지연연산 수행
        //병렬처리 가능
        //단점: 디버깅이 어려워질 수 있음   
        //람다 stream 사용시 단순 for문 혹은 while문보다 속도가 느릴 수 있다
        //불필요하게 너무 사용되면 오히려 가독성을 떨어트릴수잇다
        //기본 형태 () ->{} =>매개변수 -{}함수계체 
        //함수 몸체가 단일 실행문이면 괄호를 생략할수잇다.
        //(int x) -> {System.out.println(x);} => (x) -> System.out.println(x);
        //함수몸체가 return문 하나면 중괄호와 return 키워드를 생략할수잇다.
        //()->{return 42;} => () -> 42
        AddInterface addFunction = new AddInterface() {
            @Override
            public int add(int a, int b) {
                return a + b;
            }
        };
        AddInterface addFunctionLanbda= (a,b)->a+b;
        int result = addFunction.add(3, 5);
        int result2 = addFunctionLanbda.add(4, 6);
        System.out.println("Result: " + result);
        System.out.println("Result2: " + result2);
        //기존 빙식은 불변성을 보장하지못함
        //람다식은 불변성을 보장함
        //람다식은 함수형 프로그래밍의 핵심 개념인 불변성을 지원함

        //람다에는 메서드 리퍼런스가있다.
        addFunctionLanbda.add(10, 20);
        AddInterface methodRef = Integer::sum;
        int result3 = methodRef.add(10, 20);
        int result4 = addFunctionLanbda.add(10, 20);
        System.out.println("Result3: " + result3);
        //메서드 레퍼런스는 기존에 존재하는 메서드를 참조
        //메서드 레퍼런스는 람다식보다 더 간결하게 표현 가능
        //메서드 레퍼런스는 람다식보다 가독성이 높음
        //메서드 레퍼런스는 람다식보다 성능이 더 좋음
        //메서드 레퍼런스는 람다식보다 디버깅이 더 쉬움
        //메서드 레퍼런스는 람다식보다 재사용성이 더 높음
        //메서드 레퍼런스는 람다식보다 타입 추론이 더 잘됨
        //메서드 레퍼런스는 람다식보다 컴파일러 최적화가 더 잘됨
        //메서드 레퍼런스는 람다식보다 코드가 더 간결해짐
        //메서드 레퍼런스의 종류?

    }
    
}
