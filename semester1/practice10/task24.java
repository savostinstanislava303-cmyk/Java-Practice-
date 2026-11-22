package practice10;

interface TextProcessor {
    String process(String text);
}
interface ReversibleProcessor extends TextProcessor {
    String reverseProcess(String text);
}
class CaesarCipherProcessor implements ReversibleProcessor {
    private final int shift;
    public CaesarCipherProcessor(int shift) {
        this.shift = shift;
    }
    @Override
    public String process(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' + shift) % 26);
            } else if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' + shift) % 26);
            }
            result.append(ch);
        }
        return result.toString();
    }
    @Override
    public String reverseProcess(String text) {
        StringBuilder result = new StringBuilder();
        int reverseShift = ((shift % 26) + 26) % 26;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' - reverseShift + 26) % 26);
            } else if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' - reverseShift + 26) % 26);
            }
            result.append(ch);
        }
        return result.toString();
    }
}
class WhitespaceTrimmerProcessor implements TextProcessor {
    @Override
    public String process(String text) {
        return text.trim().replaceAll("\\s+", " ");
    }
}
public class task24 {
    public static void main(String[] args) {
        System.out.println("===== TEXT PROCESSOR =====");
        String originalText = "   Hello     Java    World!   ";
        System.out.println("Початковий текст: \"" + originalText + "\"");
        TextProcessor[] processors = {
                new WhitespaceTrimmerProcessor(),
                new CaesarCipherProcessor(3)
        };
        String processedText = originalText;
        for (TextProcessor processor : processors) {
            processedText = processor.process(processedText);
        }
        System.out.println("Оброблений текст: " + processedText);
        CaesarCipherProcessor cipher = new CaesarCipherProcessor(3);
        String decryptedText = cipher.reverseProcess(processedText);
        System.out.println("Після розшифрування: " + decryptedText);
        System.out.println("\nWhitespaceTrimmerProcessor:");
        System.out.println("Результат: "
                + new WhitespaceTrimmerProcessor().process(originalText));
    }
}
