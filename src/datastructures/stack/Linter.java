package datastructures.stack;

import java.util.Map;
import java.util.Set;

/**
 * Bracket linter: a classic use of a stack.
 *
 * <p>Purpose: check that every opening brace ( { [ in a piece of code is closed by the
 * matching brace, in the correct order. The algorithm:
 * <ol>
 *   <li>Push each opening brace onto the stack.</li>
 *   <li>For each closing brace, pop the stack and check that the popped brace matches it.
 *       If the stack is empty, the closing brace has no partner.</li>
 *   <li>At the end, any brace still on the stack was never closed.</li>
 * </ol>
 * The stack works because the most recently opened brace must be the first one closed (LIFO).
 *
 * <p>Time: O(N). Space: O(N) in the worst case (all opening braces).
 *
 * <p>NOTE (work in progress, left as written):
 * <ul>
 *   <li>The empty check is reversed: {@code if (!stack.isEmpty()) return false;} should be
 *       {@code if (stack.isEmpty())}.</li>
 *   <li>Step 3 is missing: the method returns {@code true} even if braces are still open.
 *       The sample input in {@code main} is missing a ')' and would need this check.</li>
 * </ul>
 */
public class Linter {
    public static Set<Character> OPENING_BRACES =  Set.of('[', '{', '(');
    public static Set<Character> CLOSING_BRACES =  Set.of(']', '}', ')');
    // Maps each opening brace to the closing brace it expects.
    public static Map<Character, Character> BRACES_MAP = Map.of(
            '(', ')',
            '{', '}',
            '[', ']'
    );

    private boolean isOpeningBrace(char c) {
        return OPENING_BRACES.contains(c);
    }

    private boolean isClosingBrace(char c) {
        return CLOSING_BRACES.contains(c);
    }

    private boolean isNotAMatch(char openingBrace, char closingBrace) {
        return BRACES_MAP.get(openingBrace) != closingBrace;
    }

    /** Returns true if the braces in {@code text} are balanced. Other characters are ignored. */
    private boolean lint(String text) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < text.length(); i ++) {
            char c = text.charAt(i);
            if (isOpeningBrace(c)) {
                // Remember the opening brace until its partner shows up.
                stack.push(c);
            } else if (isClosingBrace(c)) {
                // A closing brace needs an opening brace on the stack (see NOTE above).
                if (!stack.isEmpty()) {
                    return false;
                }
                // The most recent opening brace must be the one this brace closes.
                char poppedChar = stack.pop();
                if (isNotAMatch(poppedChar, c)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Linter linter = new Linter();
        String text = "(var x = {y: [1, 2, 3]}";
        System.out.println("Is valid text?: " + linter.lint(text));
    }
}
