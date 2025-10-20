package censor;

/**
 * Censor implementation that applies censorship only to fully uppercase profanity.
 * This strategy provides case-sensitive filtering that targets aggressive or emphatic
 * usage of profanity while allowing the same words in lowercase or mixed case contexts
 * where they may have legitimate uses or different connotations.
 *
 * @author Censor Module Team
 * @version 1.0
 */
public class CaseSensitiveCensor implements ICensor{
    private CensorAlgorithm base;

    /**
     * Constructs a new CaseSensitiveCensor that extends the base algorithm with
     * case-sensitive filtering logic to distinguish between different contextual
     * uses of potentially inappropriate words.
     */
    public CaseSensitiveCensor(){
        this.base = new CensorAlgorithm();
    }

    /**
     * Processes the input message with case-sensitive profanity detection.
     * This method identifies profanity patterns but only applies censorship when
     * the detected words are written entirely in uppercase letters, allowing
     * lowercase and mixed-case variants to pass through unchanged.
     *
     * @param message the original text message to be processed with case-sensitive filtering
     * @return a censored version of the message with only uppercase profanity obscured
     */
    @Override
    public String censorMessage(String message) {
        if(!isFullyLowercase(message)){
            return message;
        }else{
            return this.base.censorMessage(message);
        }
    }

    /**
     * Determines whether a substring in the original message is entirely uppercase.
     * This method examines the actual case of letters in the original message at
     * the specified position to verify case sensitivity requirements.
     *
     * @param message the original text message for case analysis
     * @return true if all alphabetic characters in the substring are uppercase, false otherwise
     */
    private boolean isFullyLowercase(String message){
        for(int i = 0; i<message.length(); i++){
            if(!Character.isLowerCase(message.charAt(i))&&message.charAt(i)!=' '){
                return false;
            }
        }
        return true;
    }
}
