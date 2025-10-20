package censor;

/**
 * Core implementation of profanity censorship algorithm that detects and filters inappropriate content.
 * This class provides the base functionality for identifying profanity in text messages, including
 * handling of leet-speak character substitutions and contextual word recognition.
 *
 * @author Censor Module Team
 * @version 1.0
 */
public class CensorAlgorithm implements ICensor {
	/**
	 * Processes and censors the input message by detecting profanity patterns and applying filtering rules.
	 * The algorithm first normalizes the text by converting leet-speak substitutions to standard letters,
	 * then identifies inappropriate content using configured word lists, and finally applies asterisk
	 * replacements while preserving the first character of detected profanity for context.
	 *
	 * @param message the original text message to be processed and censored
	 * @return a censored version of the input message with profanity replaced by asterisks
	 */
	public String censorMessage(String message) {
		char[] f = new char[message.length()];
		int[] m = new int[f.length];
		char[] result = new char[message.length()];

//		CSVReader r = new CSVReader(new CSVFormat(307), new BufferedReader(new FileReader("app/src/censor/G1.txt")));
//		all = r.getNext();

//		for(int i =0; i<all.length; i++){
//			if(i<3){
//				B[i] = all[i];
//			}else{
//				G[i-3] = all[i];
//			}
//		}

		B = SRR.getB();
		G = SRR.getG();

        int j = 0;char[] map = new char[128];
		map['1'] = map['!'] = map['|'] = map['\\'] = map['/'] = 'l';
		map['3'] = 'e';
		map['4'] = map['@'] = 'a';
		map['5'] = map['$'] = 's';
		map['6'] = 'b'; map['9'] = 'g';
		map['0'] = 'o';

		for (int i = 0; i < message.length(); i++) {
			char c = message.charAt(i);
			result[i] = c;
			if (Character.isAlphabetic(c)) {
				f[j] = Character.toLowerCase(c); m[j++] = i;
			} else if (c < map.length && map[c] != 0) {
				f[j] = map[c]; m[j++] = i;
			}
		}

		for (int k = 0; k < j; k++) {
			for (String word : B) {
				if (word.length() + k <= j && new String(f).substring(k, word.length() + k).equals(word)) {
					for (int l = 1; l < word.length(); l++) {
						result[m[l + k]] = '*';
					}
				}
			}
		}

		for (int k = 0; k < j; k++) {
			for (String word : G) {
				if (word.length() + k <= message.length() && message.toLowerCase().startsWith(word, k)) {
					for (int l = 1; l < word.length(); l++) {
						result[l + k] = message.charAt(k + l);
					}
				}
			}
		}
		return new String(result);
	}

	String[] B = new String[3];
	String[] G = new String[304];
//	String[] all = new String[307];
}
