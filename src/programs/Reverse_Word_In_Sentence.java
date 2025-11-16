package programs;

public class Reverse_Word_In_Sentence {

	public static void main(String[] args) {
		String sentence = "Hello World from Java";
        String reversedSentence = reverseWords(sentence);
        System.out.println("Original Sentence: " + sentence);
        System.out.println("Reversed Words Sentence: " + reversedSentence);
    }

    public static String reverseWords(String sentence) {
        // Resultant sentence
        String result = "";
        String word = "";

        // Loop through each character in the string
        for (int i = 0; i < sentence.length(); i++) {
            char currentChar = sentence.charAt(i);

            // If we encounter a space, reverse the current word
            if (currentChar == ' ') {
                result += reverseWord(word) + " ";
                word = ""; // Reset the word
            } else {
                word += currentChar; // Add character to the current word
            }
        }

        // Reverse the last word and append it
        result += reverseWord(word);

        return result;
    }

//Method to reverse a single word manually
public static String reverseWord(String word) {
    String reversed = "";
    for (int i = word.length() - 1; i >= 0; i--) {
        reversed += word.charAt(i);
    }
    return reversed;
}
}
