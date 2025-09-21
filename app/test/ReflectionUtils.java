import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;

public class ReflectionUtils {
	public static void main(String[] args) {
		System.out.println(Arrays.toString(getClasses("censor")));
		System.out.println(Arrays.toString(getCompiledClassFiles("censor")));
		System.out.println(Arrays.toString(getSourceFiles("app/src/censor")));
	}

	public static File[] getCompiledClassFiles(String packageName) {
		ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

		packageName = packageName.replace(".", "/");

		Enumeration<URL> resources;
		try {
			resources = classLoader.getResources(packageName);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		ArrayList<File> files = new ArrayList<>();
		while (resources.hasMoreElements())
			getFiles(new File(resources.nextElement().getFile()), packageName + "/", ".class", files);
		return files.toArray(new File[0]);
	}

	public static File[] getSourceFiles(String directory) {
		ArrayList<File> files = new ArrayList<>();
		getFiles(new File(directory), directory, ".java", files);
		return files.toArray(new File[0]);
	}

	public static Class<?>[] getClasses(String packageName) {
		ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

		packageName = packageName.replace("/", ".");

		Enumeration<URL> resources;
		try {
			resources = classLoader.getResources(packageName);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		ArrayList<Class<?>> classes = new ArrayList<>();
		while (resources.hasMoreElements())
			getClasses(new File(resources.nextElement().getFile()), packageName + ".", ".class", classes);
		return classes.toArray(new Class<?>[0]);
	}

	private static void getClasses(File directory, String packageName, String type, List<Class<?>> classes) {
		if (!directory.exists()) return;
		File[] subfiles = directory.listFiles();
		assert subfiles != null;
		for (File file : subfiles) {
			if (file.isDirectory()) {
				assert !file.getName().contains(".");
				getClasses(file, packageName + "." + file.getName(), type, classes);
			} else if (file.getName().endsWith(type)) {
				try {
					classes.add(Class.forName(packageName + file.getName().substring(0, file.getName().length() - 6)));
				} catch (ClassNotFoundException e) {
					throw new RuntimeException(e);
				}
			}
		}
	}

	private static void getFiles(File directory, String prefix, String type, List<File> files) {
		if (!directory.exists()) return;
		File[] subfiles = directory.listFiles();
		assert subfiles != null;
		for (File file : subfiles) {
			if (file.isDirectory()) {
				assert !file.getName().contains(".");
				getFiles(file, prefix + file.getName() + "/", type, files);
			} else if (file.getName().endsWith(type)) {
				files.add(file);
			}
		}
	}
}
