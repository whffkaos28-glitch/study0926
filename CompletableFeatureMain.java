import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;   
import java.util.concurrent.Executors;
public class CompletableFeatureMain {

    //비동기 처리
    //쓰레드를 여러개 해서 
    //하나의 쓰레드에서 작업하다가 다른 쓰레드 하나만 처리하도록
    //동기: 순차적으로
    //비동기: 동시에 여러개
    //명절에 여자화장실 줄이 엄청 김
    // 남자화장실 줄이 비교적 덜함
    //동기 : 앞사람의 작업이 끝날때까지 나도 대기
    //비동기 : 앞사람이 작업하는 동안 나는 다른 일을 할 수 있음


    //동기- 위에서 아래로 시간순으로 왼쪽에서 오른쪽으로
    //비동기- 동시에 여러개
    //자바에서 비동기 처리하는 방법
    //1. Thread 클래스 사용
    //2. Runnable 인터페이스 사용
    //3. ExecutorService 사용
    //4. CompletableFuture 사용 - jdk 8부터 추가됨
    //5. Reactive Programming - RxJava, Project Reactor 등
    //6. Virtual Thread - jdk 19부터 추가됨(실험적 기능)


    //비동기처리를 하기휘한 서비스 객체 executorService
    public static void main(String[] args) {
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            // 비동기 작업
            System.out.println("Running in a separate thread");
        });
        //ExecutorService를 사용하여 비동기 작업 실행
        //익스큐터라는 서비스를 만드는 작업

        //Spring 에서는 비동기방식이 기본적으로 지원됨
        //스프링 부트에서는 @Async 어노테이션을 사용하여 비동기 메소드를 쉽게 만들 수 있음
        //스프링 부트는 기본적으로 SimpleAsyncTaskExecutor를 사용하여 비동기 작업을 처리함  
        
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        var feature1 = CompletableFuture.supplyAsync(()->heavy(10),executorService)
        .thenApplyAsync(result->heavy(result),executorService);
        var factory2 = CompletableFuture.supplyAsync(()->heavy(20),executorService)
        .thenApplyAsync(result->heavy(result),executorService); 
        //thenCombineAsync는 두개의 비동기 작업을 합쳐서 하나의 결과를 만듬
        //thenCombine는 메인스레드에서 합침
        int sum = feature1.thenCombine(factory2, Integer::sum).join();
        System.out.println("Sum: "+sum);

        // 메인 스레드에서 다른 작업 수행
        System.out.println("Main thread is free to do other things");

        // 비동기 작업이 완료될 때까지 대기
        future.join();
    }
    public static int heavy(int i){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return i*10;
    }

}
