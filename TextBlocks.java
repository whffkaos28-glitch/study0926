public class TextBlocks {
    public static void main(String[] args) {

        // jdk 15부터 사용 가능
        // 여러줄 문자열을 쉽게 작성할 수 있다
        String textBlock = """
                This is a text block.
                It can span multiple lines.
                It preserves whitespace and formatting.
                """;
        String query = "SELECT * \n" +
                "FROM users \n" +
                "WHERE age > 30 \n" +
                "ORDER BY name;";
        String query2 = """
                SELECT * 
                FROM users 
                WHERE age > 30 
                ORDER BY name;
                """;
        System.out.println(textBlock);
    }

}
