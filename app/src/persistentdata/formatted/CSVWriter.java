package persistentdata.formatted;

import persistentdata.PersistentDataException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

public class CSVWriter implements FormattedWriter<String[]> {
	private final CSVFormat format;
	private final Writer writer;

	public CSVWriter(CSVFormat format, Writer writer) {
		this.format = format;
		this.writer = writer;
	}

	@Override
	public void putHeader() {
		// TODO: Complete this method according to the CSV specification, without using dedicated libraries
	}

	@Override
	public void putNext(String[] data) {
		// TODO: Complete this method according to the CSV specification, without using dedicated libraries
        try{
            if(writer instanceof StringWriter w){
                if(!w.getBuffer().toString().equals("")){
                    writer.append(format.LINE_SEPARATOR);
                }
            }
            for(int j =0; j<data.length; j++){
                for(int i =0; i<data[j].length(); i++){
                    if(hasEscapeMarker(data[j])&&i==0){
                        writer.append(format.ESCAPE_MARKER);
                    }
                    if(data[j].charAt(i)==format.ESCAPE_MARKER){
                        writer.append(format.ESCAPE_MARKER);
                        writer.append(format.ESCAPE_MARKER);
                    }else{
                        writer.append(data[j].charAt(i));
                    }
                    if(hasEscapeMarker(data[j])&&i==data[j].length()-1){
                        writer.append(format.ESCAPE_MARKER);
                    }
                }
                if(j+1!= data.length){
                    writer.append(format.FIELD_SEPARATOR);
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    boolean hasEscapeMarker(String string){
        for(int i = 0; i<string.length(); i++){
            if(string.charAt(i)== format.ESCAPE_MARKER){
                return true;
            }
        }
        return false;
    }

	@Override
	public void putFooter() {
		// TODO: Complete this method according to the CSV specification, without using dedicated libraries
	}

}
