package homwork0926;

import java.util.Optional;

public class P4_OrElseThrow_Required {
    static String externalToken(boolean asNull) {
        return asNull ? null : "token-xyz";
    }

    // (버그 유도) 나중에 터질 수 있는 코드
    static String useToken_BUGGY(String token) {
        // (예상) token이 null이면 어떤 일이?
        // NullPointerException 발생
        return token.toUpperCase();
    }

    // TODO: SAFE - orElseThrow로 null일 경우 IllegalArgumentException 발생,
    // null 아닐 경우 해당 문자열 반환
    static String useToken_SAFE(String token) {
        // TODO
        Optional<String> optionalToken = Optional.ofNullable(token);
        return optionalToken.orElseThrow(() -> new IllegalArgumentException("token is null"));
    }

    public static void main(String[] args) {
        System.out.println("== P4: orElseThrow ==");
        String tokenNotNull = externalToken(false); // null 불가능
        String tokenNull = externalToken(true); // null 가능 Optional.empty()
        // 과제 7
        System.out.println("tokenNotNull(BUGGY) → " + useToken_BUGGY(tokenNotNull)); // (예상1: ...)
        try {
            System.out.println("tokenNull(BUGGY) → " + useToken_BUGGY(tokenNull)); // (예상2: ...)
        } catch (Exception e) {
            System.out.println("BUGGY caught: " + e.getClass().getSimpleName()); // (예상3: ...)
        }
        // SAFE 검증
         System.out.println("tokenNotNull(SAFE) → " + useToken_SAFE(tokenNotNull)); //(예상4: ...)
         try {
         System.out.println("tokenNull(SAFE) → " + useToken_SAFE(tokenNull)); // (예상5:...)
         } catch (Exception e) {
         System.out.println("SAFE caught: " + e.getMessage()); //(예상6: ...)
         }
    }

}
/*
 *TODO
        Optional<String> optionalToken = Optional.ofNullable(token);
        return optionalToken.orElseThrow(() -> new IllegalArgumentException("token is null"));
 *예상1: tokenNotNull(BUGGY) → TOKEN-XYZ
 *예상2: tokenNull(BUGGY) → NullPointerException
 *예상3: BUGGY caught: NullPointerException
 *예상4: tokenNotNull(SAFE) → TOKEN-XYZ
 *예상5: catch 구문으로 넘어감
 *예상6: SAFE caught: token is null
    orElseThrow는 값이 없을 때 Exception을 핸들링할수 있다. 

 */