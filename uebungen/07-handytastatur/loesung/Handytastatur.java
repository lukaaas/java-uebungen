import java.util.Scanner;

public class Handytastatur {

    public static void main(String[] args) {
        String text = new Scanner(System.in).nextLine();

        StringBuilder nummer = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            nummer.append(taste(text.charAt(i)));
        }
        System.out.println(nummer);
    }

    static char taste(char zeichen) {
        return switch (Character.toUpperCase(zeichen)) {
            case 'A', 'B', 'C' -> '2';
            case 'D', 'E', 'F' -> '3';
            case 'G', 'H', 'I' -> '4';
            case 'J', 'K', 'L' -> '5';
            case 'M', 'N', 'O' -> '6';
            case 'P', 'Q', 'R', 'S' -> '7';
            case 'T', 'U', 'V' -> '8';
            case 'W', 'X', 'Y', 'Z' -> '9';
            default -> zeichen; // Ziffern, Leerzeichen und alles andere
        };
    }
}
