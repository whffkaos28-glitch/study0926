public interface MeterMordenJavaInterface {

    double measure();
    //Jpa에서 많이쓰임 
    //정적 메서드 패턴 
    //아토패아수거 1개일땐 람다식으로 표현가능
    static void displayInfo() {
        System.out.println("This is a Modern Java Interface.");
    }
    default void resetMeter() {
        System.out.println("Meter reset to zero - Modern Java Interface");
    }
}