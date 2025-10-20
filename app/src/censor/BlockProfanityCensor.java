package censor;

/**
 * Censor implementation that completely blocks messages containing any detected profanity.
 * This strategy takes a zero-tolerance approach by replacing the entire message with a
 * blocking indicator when any inappropriate content is identified, rather than attempting
 * to censor specific words within the message.
 *
 * @author Censor Module Team
 * @version 1.0
 */
public class BlockProfanityCensor implements ICensor{

    private CensorAlgorithm base;

    /**
     * Constructs a new BlockProfanityCensor that uses the base censorship algorithm
     * for profanity detection while applying a more restrictive blocking strategy.
     */
    public BlockProfanityCensor(){
        this.base = new CensorAlgorithm();
    }

    /**
     * Processes the input message and returns a blocked indicator if any profanity is detected.
     * This method uses the base censorship algorithm to identify inappropriate content,
     * but instead of censoring specific words, it completely blocks the entire message
     * when any profanity is found by returning a standardized blocking message.
     *
     * @param message the original text message to be evaluated for profanity
     * @return the original message if no profanity is detected, or "[BLOCKED]" if any profanity is found
     */
    @Override
    public String censorMessage(String message) {
        String temp = base.censorMessage(message);
        if(temp.equals(message)){
            return message;
        }else{
            return "[BLOCKED]";
        }
    }
}
