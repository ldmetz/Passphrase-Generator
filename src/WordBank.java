//Levi Metzger
//Passphrase Generator
import java.io.*;
import java.util.*;
public class WordBank {
    private ArrayList<String> wordList;
    private HashSet<Integer> wordLengths;

    /**
     * Public constructor that populates the ArrayList with all the words in the given file
     * @param filePath The path of the file from which to construct the WordBank
     * @throws FileNotFoundException
     */

    public WordBank(String filePath) throws FileNotFoundException{
        createWordList(0, filePath);
    }

    /**
     * Public constructer that populates the word ArrayList with words from the given file of a specific length
     * @param wordSize the size of the words to be included in the WordBank
     * @param filePath the path of the file from which to construct the WordBank
     * @throws FileNotFoundException
     */

    public WordBank(int wordSize, String filePath) throws FileNotFoundException{
        createWordList(wordSize, filePath);
    }

    /**
     * Private helper method that reads a file and places each word into an ArrayList
     * @param wordSize the length of the words to be placed in the ArrayList. If wordSize is less than 1 all words will be included
     * @param filePath the path for the file that is to be read
     * @throws FileNotFoundException
     */

    private void createWordList(int wordSize, String filePath) throws FileNotFoundException{
        wordList = new ArrayList<>();
        wordLengths = new HashSet<>();
        Scanner fileScnr = new Scanner(new FileInputStream(filePath));
        String word;

        if(wordSize <= 0){
            while(fileScnr.hasNext()){
                word = fileScnr.next();
                wordList.add(word);
                wordLengths.add(word.length());
            }
        }
        else{
            wordLengths.add(wordSize);
            while(fileScnr.hasNext()){
                word = fileScnr.next();
                if(word.length() == wordSize){
                    wordList.add(word);
                }
            }
        }
        fileScnr.close();
    }

    /**
     * Returns a random word
     * @return a string object randomly selected from the word bank
     */

    public String getRandomWord(){
        String word;
        Random randGen = new Random();
        word = wordList.get(randGen.nextInt(wordList.size()));
        return word;
    }

    /**
     * Returns a random word of the specified length
     * @param length the length of the word to be returned
     * @return a String object randomly selected from the word bank
     */

     public String getRandomWord(int length){
        String word = null;
        if(hasWordLength(length)){
            Random randGen = new Random();
            do{
                word = wordList.get(randGen.nextInt(wordList.size()));
            } while(word.length() != length);
        }
        return word;
    }

    /**
     * Checks whether the word bank has a word of the specified length
     * @param length the number of characters in a word
     * @return a boolean value indicating whether a word of the specified length exists in the word bank
     */

    public boolean hasWordLength(int length){
        if(wordLengths.contains(length)){
            return true;
        }
        return false;
    }

    /**
     * Checks whether the word bank contains a specified word
     * @param word the word to check
     * @return a boolean value indicating whether the word exists in the word bank
     */

    public boolean hasWord(String word){
        for(String s : wordList){
            if(s.equalsIgnoreCase(word)){
                return true;
            }
        }
        return false;
    }
}
