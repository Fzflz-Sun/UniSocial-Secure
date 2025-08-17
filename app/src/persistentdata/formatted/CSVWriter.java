package persistentdata.formatted;

import persistentdata.PersistentDataException;

import java.io.IOException;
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
	}

	@Override
	public void putFooter() {
		// TODO: Complete this method according to the CSV specification, without using dedicated libraries
	}

}
