public class OOPSBannerApp {

    static class CharacterPattern {
        private final char character;
        private final String[] pattern;

        CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        char getCharacter() {
            return character;
        }

        String[] getPattern() {
            return pattern;
        }
    }

    static CharacterPattern getPattern(char ch) {
        for (CharacterPattern cp : patterns) {
            if (cp.getCharacter() == ch) {
                return cp;
            }
        }
        return null;
    }

    static CharacterPattern[] patterns = {
        new CharacterPattern('O', new String[]{
            "  *****  ",
            " *     * ",
            "*       *",
            "*       *",
            "*       *",
            " *     * ",
            "  *****  "
        }),
        new CharacterPattern('P', new String[]{
            " ******  ",
            " *     * ",
            " *     * ",
            " ******  ",
            " *       ",
            " *       ",
            " *       "
        }),
        new CharacterPattern('S', new String[]{
            "****** ",
            " *      ",
            " *      ",
            " ****** ",
            "      * ",
            " *    * ",
            "  ****  "
        })
    };

    public static void main(String[] args) {

        CharacterPattern o = getPattern('O');
        CharacterPattern p = getPattern('P');
        CharacterPattern s = getPattern('S');

        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = new StringBuilder()
                    .append(o.getPattern()[i]).append(" ")
                    .append(o.getPattern()[i]).append(" ")
                    .append(p.getPattern()[i]).append(" ")
                    .append(s.getPattern()[i])
                    .toString();
        }

        for (String line : banner) {
            System.out.println(line);
        }
    }
}