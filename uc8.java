import java.util.*;

public class uc8 {

    static Map<Character, String[]> buildMap() {
        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        map.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        map.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });

        return map;
    }

    static void printBanner(String word, Map<Character, String[]> map) {
        for (int i = 0; i < 5; i++) {
            StringBuilder line = new StringBuilder();
            for (char c : word.toCharArray()) {
                line.append(map.get(c)[i]).append("  ");
            }
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        Map<Character, String[]> map = buildMap();
        printBanner("OOPS", map);
    }
}