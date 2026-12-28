package fr.nsenave.aoc2026.day05;

public class ButtonParser {

    public static Button parse(String buttonString) {
        if (!isEnclosedWithBrackets(buttonString)) {
            throw new IllegalArgumentException("Not surrounded by square brackets.");
        }
        String content = buttonString.substring(1, buttonString.length() - 1);
        if ("oct".equals(content))
            return new OctalButton();
        if ("bksp".equals(content))
            return new RemoveButton();
        if (content.charAt(0) == '*')
            return new MultiplyButton(Integer.parseInt(content.substring(1)));
        if (content.charAt(0) == '/')
            return new DivideButton(Integer.parseInt(content.substring(1)));
        if (content.contains("->")) {
            String[] values = content.split("->");
            return new ReplaceButton(Integer.parseInt(values[0]), Integer.parseInt(values[1]));
        }
        return new AppendButton(Integer.parseInt(content));
    }

    private static boolean isEnclosedWithBrackets(String buttonString) {
        char firstChat = buttonString.charAt(0);
        char lastChar = buttonString.charAt(buttonString.length() - 1);
        return firstChat == '[' && lastChar == ']';
    }

}
