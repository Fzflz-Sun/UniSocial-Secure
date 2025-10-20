package persistentdata.formatted;

import persistentdata.PersistentDataException;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class CSVReader implements FormattedReader<String[]> {
	private final CSVFormat format;
	private final Reader reader;

	public CSVReader(CSVFormat format, Reader reader) {
		this.format = format;
		this.reader = reader;
	}

	public boolean hasNext() {
        try{
			reader.mark(1);
			int c = reader.read();
			reader.reset();
			return c!= -1;
		} catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

	// These format strings are provided to give you some ideas about what error cases might be encountered,
	// but they aren't complete. If you haven't seen these before, you can fill in the %s with .formatted:
	// for example, "hello %s".formatted("Bernardo") returns "hello Bernardo"
	private static final String LINE_TOO_SHORT_MESSAGE = "Line was too short: expected %s fields but found %s";
	private static final String LINE_TOO_LONG_MESSAGE = "Line was too long: expected %s fields";
	private static final String IMPROPER_ESCAPE_MESSAGE = "EOF reached unexpectedly while escaped";
	private static final String REACHED_EOF_MESSAGE = "Already reached end of file while reading";
	private static final String MISMATCHED_ESCAPE = "Error Mismatched Escape";

	public String[] getNext() {
		// TODO: Complete this method according to the CSV specification, without using dedicated libraries
		try {
			reader.mark(1);
			int peek = reader.read();
			reader.reset();
			if (peek == -1) {
				throw new CSVIOException(REACHED_EOF_MESSAGE);
			}
		} catch (IOException ioe) {
			throw new CSVIOException(REACHED_EOF_MESSAGE);
		}

		try{
			List<String> list = new ArrayList<>();
			for(int i = 0; i< format.COLUMN_COUNT; i++){
				StringBuilder sb = new StringBuilder();
				int c =  reader.read();
				if((char)c!=(int)format.ESCAPE_MARKER){
					for(; c!= format.FIELD_SEPARATOR && c!=-1 && c!= format.LINE_SEPARATOR; c =  reader.read()){
						if (c == format.ESCAPE_MARKER) {
							throw new CSVIOException(MISMATCHED_ESCAPE);
						}
						sb.append((char) c);
					}
					if ((c == format.LINE_SEPARATOR || c == -1) && i < format.COLUMN_COUNT - 1) {
						throw new CSVIOException(LINE_TOO_SHORT_MESSAGE.formatted(format.COLUMN_COUNT, i + 1));
					}
					list.add(sb.toString());
				}else{
					int numOfEscape = numNextEscape();
					if(numOfEscape<=1){
						do{
							c=reader.read();
							if(c==format.ESCAPE_MARKER && isEnd()){
								list.add(sb.toString());
								reader.read();
								break;
							}else if(c==format.ESCAPE_MARKER){
								reader.mark(1);
								int temp = reader.read();
								if((char)temp==format.ESCAPE_MARKER){
									sb.append((char) c);
								}else{
									throw new CSVIOException(MISMATCHED_ESCAPE);
								}
							}else{
								if (c == -1) {
									throw new CSVIOException(IMPROPER_ESCAPE_MESSAGE);
								}
								sb.append((char) c);
							}
						}while (c!=-1);
						if (c == -1) {
							throw new CSVIOException(IMPROPER_ESCAPE_MESSAGE);
						}
					}else{
						c=reader.read();
						OutLoop:
						for(;c!=-1;c = reader.read()){//add rest
							if(c==format.ESCAPE_MARKER && isEnd()){//is last?
								for(;;reader.read()){
									c=reader.read();
									if(c==format.ESCAPE_MARKER){
										sb.append((char) c);
									}else{
										list.add((sb.toString()));
										break OutLoop;
									}
								}
							}else{//add ordinary element
								for(;c==format.ESCAPE_MARKER;c=reader.read()){//add escape marker
									reader.mark(1);
									int temp = reader.read();
									if(temp==format.ESCAPE_MARKER){
										sb.append((char) c);
										continue OutLoop;
									}else{
										throw new CSVIOException(MISMATCHED_ESCAPE);
									}
								}
								sb.append((char) c);//add other elements
							}
						}
						if (c == -1) {
							throw new CSVIOException(IMPROPER_ESCAPE_MESSAGE);
						}
					}
				}
			}
			return list.toArray(new String[list.size()]);
		}catch (IOException e){
			throw new RuntimeException(e);
		}
	}

	private boolean isEnd() throws IOException {
			reader.mark(1);
			int c = reader.read();
			if(c==-1 || c==format.FIELD_SEPARATOR || c==format.LINE_SEPARATOR){
				reader.reset();
				return true;
			}else{
				reader.reset();
				return false;
			}
	}

	private int numNextEscape() throws IOException {
		int count =1;
		reader.mark(Integer.MAX_VALUE);
		int temp = reader.read();
		for(; temp== format.ESCAPE_MARKER; temp=reader.read()){
			count++;
		}
		int next = temp;
		if((next == format.FIELD_SEPARATOR || next == format.LINE_SEPARATOR || next == -1) && (count % 2 == 0)){//empty cell
			reader.reset();
			return count/2;
		}else{
			reader.reset();
			return count;
		}
	}

	public static class CSVIOException extends PersistentDataException {
		public CSVIOException(String message) {
			super(message);
		}

	}
}
