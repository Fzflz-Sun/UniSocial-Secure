import censor.CensorUsageDemo;
import censor.ICensor;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import java.io.*;
import java.lang.reflect.*;
import java.nio.file.Files;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.*;

@RunWith(JUnit4.class)
public class CensorDesignTests {
	private static final String[] DEFAULT_METHODS =
			{"equals", "toString", "hashCode", "getClass", "notify", "notifyAll", "wait"};
	private static boolean isPublicMethod(Method method) {
		return isCustomMethod(method) && Modifier.isPublic(method.getModifiers());
	}
	public static boolean isCustomMethod(Method method) {
		for (String defaultMethod : DEFAULT_METHODS) {
			if (defaultMethod.equals(method.getName())) return false;
		}
		return true;
	}
	@Test(timeout = 100)
	public void facadeDesignPattern() {
		List<String> publicMethods = new ArrayList<>();
		List<String> publicFields = new ArrayList<>();
		Set<String> methodSet = new HashSet<>();
		for (Class<?> clazz : ReflectionUtils.getClasses("censor")) {
			if (clazz.getName().contains("CensorUsageDemo") || clazz.isInterface()) continue;
			for (Method method : clazz.getMethods()) {
				if (isPublicMethod(method)) {
					publicMethods.add(clazz.getName() + "." + method.getName());
					methodSet.add(method.getName());
				}
			}
			for (Field field : clazz.getFields()) {
				publicFields.add(clazz.getName() + "." + field.getName());
			}
		}
		System.out.println("Public methods: " + Arrays.toString(publicMethods.toArray()));
		System.out.println("Public fields: " + Arrays.toString(publicFields.toArray()));
		if (methodSet.size() > 1)
			fail("This package is a good candidate for Facade. It should only have one public method.");
		if (publicFields.size() > 0)
			fail("This package is a good candidate for Facade. It should have no public fields.");
	}

	private boolean isValidPackageName(String name) {
		return name.toLowerCase().equals(name);
	}

	private boolean isValidClassName(String name) {
		if (name.length() > 0 && Character.isLowerCase(name.charAt(0))) return false;
		for (char c : name.toCharArray()) {
			if (!Character.isAlphabetic(c)) return false;
		}
		return true;
	}

	private boolean isValidFieldName(String name) {
		if (name.length() > 0 && Character.isUpperCase(name.charAt(0))) return false;
		for (char c : name.toCharArray()) {
			if (!Character.isAlphabetic(c) && !Character.isDigit(c)) return false;
		}
		return name.length() >= 3;
	}

	private boolean isValidFinalFieldName(String name) {
		if (name.length() > 0 && name.charAt(0) == '_') return false;
		for (char c : name.toCharArray()) {
			if (!((Character.isAlphabetic(c) && Character.isUpperCase(c)) || c == '_')) return false;
		}
		return name.length() >= 3;
	}

	@Test(timeout = 100)
	public void namingConventions() {
		for (Class<?> clazz : ReflectionUtils.getClasses("censor")) {
			String name = clazz.getName();
			String packageName = name.substring(0, name.lastIndexOf('.'));

			assertTrue("Package name " + packageName + " deviates from convention", isValidPackageName(packageName));

			String className = name.substring(name.lastIndexOf('.') + 1);
			for (String subname : className.split("\\$"))
				assertTrue("Class name " + subname + " deviates from convention", isValidClassName(subname));


			for (Method method : clazz.getMethods())
				assertTrue("Method name " + className + "." + method.getName() + " deviates from convention",
						isValidFieldName(method.getName()));


			for (Field field : clazz.getFields()) {
				String f = field.getName();
				boolean valid = Modifier.isFinal(field.getModifiers()) ? isValidFinalFieldName(f) : isValidFieldName(f);
				assertTrue("Field name " + className + "." + f + " deviates from convention", valid);
			}
		}
	}

	@Test(timeout = 100)
	public void noGodClasses() {
		String maxName = "";
		long maxSize = 0;
		for (File file : ReflectionUtils.getCompiledClassFiles("censor")) {
			if (file.length() > maxSize) {
				maxSize = file.length();
				maxName = file.getName();
			}
		}

		assertTrue("Class " + maxName + " is too large (" + maxSize + " bytes)", maxSize <= 2250);
		System.out.println("Largest class is " + maxName + " (" + maxSize + " bytes)");
	}

	@Test(timeout = 100)
	public void appropriateJavadocs() throws IOException {
		List<File> files = new ArrayList<>();
		files.addAll(List.of(ReflectionUtils.getSourceFiles("app/src/censor")));
		files.addAll(List.of(ReflectionUtils.getSourceFiles("../app/src/censor")));
		for (File file : files) {
			String path = file.getPath().replace("../", "").replace("\\", ".").replace("//", ".");
			assert path.startsWith("app.src.censor.");
			path = path.substring(15);
			assert path.endsWith(".java");
			path = path.substring(0, path.length()-5);

			int definedMethods = 0;

			for (Class<?> clazz : ReflectionUtils.getClasses("censor")) {
				String name = clazz.getName();
				assert name.startsWith("censor.");
				name = name.substring(7);
				int end = name.indexOf('$');
				if (end == -1) end = name.length();
				name = name.substring(0, end);

				if (name.equalsIgnoreCase(path)) {
					for (Method method : clazz.getMethods()) {
						if (isCustomMethod(method)) definedMethods++;
					}
				}
			}

			String text = Files.readString(file.toPath());
			Matcher matcher = Pattern.compile(JAVADOC_REGEX).matcher(text);

			int totalCommentLength = 0;
			int totalCommentCount = 0;

			while (matcher.find()) {
				totalCommentLength += matcher.group(1).replaceAll("[^a-zA-Z]", "").length();
				totalCommentCount++;
			}

			if (totalCommentCount < definedMethods)
				fail("Not every method in " + file + " is documented by javadocs (" + totalCommentCount + " / " + definedMethods + " methods documented).");
			if (totalCommentLength < definedMethods * 20)
				fail(file + " is not well-documented by javadocs (javadocs collectively too short).");

			System.out.println("All " + definedMethods + " methods are well-documented in " + file.getName());
		}
	}

	// https://stackoverflow.com/questions/1657066/java-regular-expression-finding-comments-in-code#1740692
	private static final String COMMENT_REGEX = "//.*|(\"(?:\\\\[^\"]|\\\\\"|.)*?\")|(?s)/\\*.*?\\*/";
	private static final String JAVADOC_REGEX = "/\\*{2,}([^/]*)\\*/";

	@Test(timeout = 500)
	public void noCodeDuplication() throws IOException {
		System.out.println("Checking code duplication...");
		StringBuilder builder = new StringBuilder();
		for (File file : ReflectionUtils.getSourceFiles("app/src/censor")) {
			builder.append(Files.readString(file.toPath())).append("#");
		}
		for (File file : ReflectionUtils.getSourceFiles("../app/src/censor")) {
			builder.append(Files.readString(file.toPath())).append("#");
		}

		String text = builder.toString().replaceAll(COMMENT_REGEX, "$1 ");

		char[] filteredString = new char[text.length()];
		int[] stringIndices = new int[text.length()];

		int i = 0;
		int j = -1;

		boolean previousWasIdentifier = false;
		boolean previousWasWhitespace = false;
		for (char c : text.toCharArray()) {
			j++;
			boolean identifier = allowedInIdentifier(c);
			boolean whitespace = Character.isWhitespace(c);
			if (identifier) {
				if (previousWasIdentifier) continue;
				previousWasIdentifier = true;
				previousWasWhitespace = true;
				stringIndices[i] = j;
				filteredString[i++] = 'a';
			} else if (whitespace) {
				previousWasIdentifier = false;
				if (previousWasWhitespace) continue;
				previousWasWhitespace = true;
				stringIndices[i] = j;
				filteredString[i++] = ' ';
			} else {
				previousWasIdentifier = false;
				stringIndices[i] = j;
				filteredString[i++] = c;
			}
		}

		int[] bestParameters = longestDuplicatedSubstring(new String(Arrays.copyOf(filteredString, i)));
		int bestI1 = stringIndices[bestParameters[0] - bestParameters[2] + 1];
		int bestJ1 = stringIndices[bestParameters[1] - bestParameters[2] + 1];
		int bestI2 = stringIndices[bestParameters[0]+2]-1;
		int bestJ2 = stringIndices[bestParameters[1]+2]-1;
		String firstSnippet = "...\n" + text.substring(bestI1, bestI2).replaceAll("\t", "") + "...";
		String secondSnippet = "...\n" + text.substring(bestJ1, bestJ2).replaceAll("\t", "") + "...";

		System.out.println("Longest materially duplicated code is " + bestParameters[2] + " tokens in length:");
		System.out.println("\n" + firstSnippet + "\n\n\tand\n\n" + secondSnippet);

		if (bestParameters[2] > 40)
			fail("Source code contains sections of similar code that are too long. Code duplication is a severe code smell.");
	}

	private static int[] longestDuplicatedSubstring(String input) {
		int[][] bestLengthEndingAt = new int[input.length()][input.length()];
		int bestLength = 0, bestI = 0, bestJ = 0;

		for (int i = 1; i < input.length(); i++) {
			for (int j = 0; j < i; j++) {
				if (input.charAt(i) != input.charAt(j)) continue;
				bestLengthEndingAt[i][j] = (j == 0 ? 0 : bestLengthEndingAt[i-1][j-1]) + 1;

				if (bestLengthEndingAt[i][j] <= bestLength) continue;
				bestLength = bestLengthEndingAt[i][j];
				bestI = i;
				bestJ = j;
			}
		}

		return new int[] {bestI, bestJ, bestLength};
	}

	private static boolean allowedInIdentifier(char c) {
		return Character.isAlphabetic(c) || Character.isDigit(c) || c == '_';
	}

	@Test(timeout = 100)
	public void bugFixed() {
		assertEquals("Bug not yet squashed", "hello",
				CensorUsageDemo.censorProfanity().censorMessage("hello"));
	}

	private static boolean sameClasses(ICensor a, ICensor b) {
		return a.getClass().equals(b.getClass());
	}

	private final String[][] TEMPLATE_TESTS = {
			new String[] {"Hell", "H***", "[BLOCKED]", "Hell", "Hell"},
			new String[] {"heaven and hell", "heaven and h***", "[BLOCKED]", "heaven and h***", "heaven and hell"},
			new String[] {"good message", "good message", "good message", "good message", "good message"},
			new String[] {"bernardo", "bernardo", "bernardo", "bernardo", "b*******"}
	};

	@Test(timeout = 500)
	public void templateDesignPattern() {
		ICensor first  = CensorUsageDemo.censorProfanity();
		ICensor second = CensorUsageDemo.blockProfanity();
		ICensor third  = CensorUsageDemo.censorProfanityCaseSensitive();
		ICensor fourth = CensorUsageDemo.censorBernardo();
		if (first == null || second == null || third == null || fourth == null)
			fail("censor.CensorUsageDemo returns null for at least one of its methods; it may not have been implemented yet.");

		if (sameClasses(first, second) || sameClasses(first, third) || sameClasses(second, third) ||
				sameClasses(first, fourth) || sameClasses(second, fourth) || sameClasses(third, fourth))
			fail("In the template design pattern, each different overriding strategy must use its own class");

		for (String[] testCase : TEMPLATE_TESTS) {
			assertEquals("censor.CensorUsageDemo.censorProfanity not working properly",
					testCase[1], first.censorMessage(testCase[0]));
			assertEquals("censor.CensorUsageDemo.blockProfanity not working properly",
					testCase[2], second.censorMessage(testCase[0]));
			assertEquals("censor.CensorUsageDemo.censorProfanityCaseSensitive not working properly",
					testCase[3], third.censorMessage(testCase[0]));
			assertEquals("censor.CensorUsageDemo.censorBernardo not working properly",
					testCase[4], fourth.censorMessage(testCase[0]));
		}
	}
}