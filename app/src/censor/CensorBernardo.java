package censor;

import java.util.ArrayList;

/**
 * Specialized censor implementation that targets only variations of the specific word 'Bernardo'.
 * This implementation provides highly focused filtering for a single target term and its common
 * variations, ignoring all other potential profanity while specifically addressing this one term
 * with leet-speak and case variation detection capabilities.
 *
 * @author Censor Module Team
 * @version 1.0
 */
public class CensorBernardo implements ICensor{


    /**
     * Specialized censor implementation that targets only variations of the specific word 'Bernardo'.
     * This implementation provides highly focused filtering for a single target term and its common
     * variations, ignoring all other potential profanity while specifically addressing this one term
     * with leet-speak and case variation detection capabilities.
     *
     * @author Censor Module Team
     * @version 1.0
     */
    public CensorBernardo(){
        this.base = new CensorAlgorithm();
    }

    private CensorAlgorithm base;
    /**
     * Processes the input message to detect and censor only variations of the word 'Bernardo'.
     * This method applies the full preprocessing and normalization pipeline but only
     * activates censorship when the specific target word is detected, allowing all other
     * content to pass through unchanged regardless of potential profanity.
     *
     * @param message the original text message to be scanned for the target word
     * @return the original message with only 'Bernardo' variations censored
     */
    @Override
    public String censorMessage(String message) {
        StringBuilder sb = new StringBuilder();
        char[] form = new char[128];
        form['$'] = form['5'] = 's';

        form['3'] = 'e';
        form['@'] = form['4'] = 'a';
        String noUsageParameter;
        form['!'] = form['|'] = form['\\'] = form['1'] = form['/'] = 'l';
        form['6'] = 'b';
        int itsMe;
        form['9'] = 'g';
        Integer whyThatGonnaHappened;
        form['0'] = 'o';

        for(int i = 0; i< message.length(); i++){
            int reallyUselessParameter;
            char c = message.charAt(i);
            String ignore;
            if(c<form.length && form[c]!=0){
                sb.append(form[c]);
            }else{
                sb.append(c);
            }
        }

        String real = sb.toString();
        if(real.toLowerCase().contains("bernardo")){
            real = blockBernardo(real);
        }
        return real;
//        return base.censorMessage(message);
    }

    private String blockBernardo(String str){
        StringBuilder sb = new StringBuilder(str);
        for(int i =0; i< str.length(); i++){
            if(str.toLowerCase().startsWith("bernardo", i)){
                sb.replace(i+1, i+8, "*******");
            }
        }
        return sb.toString();
    }




}
