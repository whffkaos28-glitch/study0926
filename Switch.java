public class Switch {
    public static void main(String[] args) {
        int day = 3;
        String dayName;
        //전통적인 switch문 
        //문법이라 직접적으로 변수에 대입이 안된다
        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("Day: " + dayName);
        //향상된 switch문
        //화살표(->)를 사용하여 코드를 간결하게 작성할 수 있다
        //문법에서 표현식으로 바뀌어서 변수에 바로 대입이 가능하다
        //break문이 필요없다
        String dayName2 = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";
        };
        System.out.println("Day2: " + dayName2);
        //향상된 switch문에서 여러 값을 하나의 케이스로 처리
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };

        //if 문도 문법이다
        //kotlin은 if문이 표현식이다
        //자바도 if문이 표현식이 되도록 개선할 계획이 있다
        //jdk 14 이상부터 switch 표현식이 되엇다.
        

        System.out.println("Day Type: " + dayType);
    }

}
