package ai0825;

import java.util.Random;

public class PhraseArray {
    public static void main(String[] args) {
        String[] phrase = {"This too shall pass away.","All we have is now.","No sweat, no sweet.","You will never know until you try." };

        Random random = new Random();
        int randomIndex = random.nextInt(phrase.length);
        System.out.println("Today's Phrase: " + phrase[randomIndex]);
    }
}
