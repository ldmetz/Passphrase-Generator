//Levi Metzger
//Passphrase Generator
import java.io.FileNotFoundException;
import java.util.*;
public class PassphraseGenerator {
    WordBank wordBank;

    /**
     * Public constructor that also constructs a WordBank object
     * @param filePath the file path for the WordBank object. The program will exit if an invalid file path is provided
     */
    
    public PassphraseGenerator(String filePath){
        try{
            wordBank = new WordBank(filePath);
        }
        catch(FileNotFoundException f){
            System.out.println(f.getMessage());
            System.exit(0);
        }
    }

    /**
     * Generates and outputs random passphrases according to user specifications
     * @param scnr Scanner object to collect user input
     */

    public void passphraseBuilder(Scanner scnr){
        String passphrase;
        int numPhrases, numWords, wordLength;
        boolean createPhrases = true;

        System.out.println("Random Passphrase Generator\n");

        while(createPhrases){
            System.out.print("How many passphrases do you want to generate? ");
            numPhrases = getInt(scnr);
            System.out.print("How many words should be in each passphrase? ");
            numWords = getInt(scnr);
            System.out.print("What length do you want each word to be (Enter 0 for random length)? ");
            wordLength = getInt(scnr);

            if(wordLength > 0 && !wordBank.hasWordLength(wordLength)){
                System.out.println("The word list has no words with " + wordLength + " characters.");
            }

            else{
                System.out.println("\nHere are your random passphrases:\n");
                for(int i = 0; i < numPhrases; i++){
                    passphrase = "";
                    for(int j = 0; j < numWords; j++){
                        if(wordLength == 0){
                            passphrase = passphrase.concat(wordBank.getRandomWord());
                        }
                        else{
                            passphrase = passphrase.concat(wordBank.getRandomWord(wordLength));
                        }
                    }
                    System.out.println(passphrase);
                }
            }

            System.out.print("\nDo you want to create more passphrases? (Y or N) ");
            createPhrases = yesOrNo(scnr);
        }
    }

    /**
     * Returns a non-negative integer from system input
     * @param scnr Scanner object to gather input
     * @return The integer input by the user
     */

    private int getInt(Scanner scnr){
        int num = -1;
        while(num < 0){
            try{
                num = scnr.nextInt();
                if(num < 0){
                    throw new Exception("Error, input may not be negative.");
                }
            }
            catch(InputMismatchException i){
                System.out.print("Invalid entry, you must enter an integer value. ");
                scnr.next();
            }
            catch(Exception e){
                System.out.print(e.getMessage() + " Try again: ");
            }
        }
        return num;
    }

    /**
     * Returns a boolean value based on user input of Y or N
     * @param scnr Scanner to gather user input
     * @return boolean value indicating user choice
     */

    private boolean yesOrNo(Scanner scnr){
        String s = scnr.next();
        while(!(s.equalsIgnoreCase("y") || s.equalsIgnoreCase("n"))){
            System.out.print("Invalid entry, you must enter Y or N. ");
            s = scnr.next();
        }
        if(s.equalsIgnoreCase("y")){
            return true;
        }
        return false;
    }
}
