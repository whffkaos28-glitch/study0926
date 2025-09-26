public class PatternMatching {

    public static void main(String[] args) {
        Object obj = "Hello, World!";
        Object obj2 = 12345;
        Object obj3 = 12.34;
        Object obj4 = true;
        Object obj5 = 'A';
        // Object 는 모든 클래스의 최상위 부모 클래스이다
        // 따라서 Object 타입의 변수에는 모든 타입의 값을 할당할 수 있다.
        // 하지만 Object 타입의 변수에 저장된 값을 사용하려면
        // 반드시 원래 타입으로 형변환(casting) 해야 한다.
        // 타입에 필요한 메서드를 호출하려면 반드시 원래 타입으로 형변환 해야 한다.
        // 따라서 instanceof 연산자를 사용하여 타입을 확인한 후에 형변환 해야 한다.
        // 자바 16부터는 패턴 매칭(pattern matching) 기능이 추가되어
        // instanceof 연산자와 형변환을 동시에 수행할 수 있다.
        // 패턴 매칭을 사용하면 코드가 간결해진다.
        
        //사람 //이름 나이 주소 주민번호   <-이것을 기본골자로쓴다
        //학생 // 반 번호 학년
        //선생님 // 반 번호 직급 담당과목
        //관리자 // 반 번호 부서 직급
        // 사람을 가져오고 너 학생이니 선생님이니 물어봄(instanceof)

        String s = (String) obj; // 형변환 이전 자바문법
        if (obj instanceof String str) {

            System.out.println("The length of the string is: " + str.length());
        } else {
            System.out.println("The object is not a string.");
        }
    }
}
