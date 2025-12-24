//Levi Metzger
//Passphrase Generator
import java.util.*;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scnr = new Scanner(System.in);
        PassphraseGenerator passphraseGenerator = new PassphraseGenerator("Word List.txt");
        passphraseGenerator.passphraseBuilder(scnr);
    }
}