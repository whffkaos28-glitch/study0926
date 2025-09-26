public interface MeterInterface {
    //인터페이스는 추상메서드와 상수만 가질 수 있다
    //인터페이스는 다중 상속이 가능하다
    //인터페이스는 구현체가 필요없다
    //인터페이스는 객체를 생성할 수 없다
    //인터페이스는 기본적으로 public abstract이다
    //인터페이스의 메서드는 public abstract이다
    //인터페이스의 상수는 public static final이다
    //자바 8부터 인터페이스에 디폴트 메서드와 static 메서드를 추가할 수 있다
    //디폴트 메서드는 구현체가 필요없다
    //디폴트 메서드는 구현체에서 오버라이드할 수 있다
    //static 메서드는 인터페이스 이름으로 호출할 수 있다
    double measure(); // 추상 메서드

    int getMeterReading(); // 추상 메서드

    default void resetMeter() { // 디폴트 메서드
        System.out.println("Meter reset to zero.");
    }

    static void displayInfo() { // static 메서드
        System.out.println("This is a Meter Interface.");
    }
}