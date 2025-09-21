import censor.CensorUsageDemo;
import censor.ICensor;
import org.junit.BeforeClass;
import org.junit.runners.Parameterized;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.Arrays;
import java.util.Collection;

import static junit.framework.TestCase.assertEquals;

@RunWith(Parameterized.class)
public class CensorLogicTests {
	private static ICensor censor;
	@BeforeClass
	public static void beforeClass() {
		censor = CensorUsageDemo.censorProfanity();
	}

	@Parameterized.Parameter(0) public String in;

	@Parameterized.Parameter(1) public String out;

	@Parameterized.Parameters(name = "{0}")
	public static Collection<Object[]> parameters() {
		return Arrays.asList( new Object[][] {
				{ "normal message", "normal message" },
				{ "help yourself", "help yourself" },
				{ "go to hell", "go to h***" },
				{ "go to hell or else", "go to h*** or else"},
				{ "hell hell hell", "h*** h*** h***" },
				{ "h e l l he'll helll", "h * * * he'll h***l" },
				{ "h3ll", "h***" },
				{ "H3||", "H***" },
				{ "", "" },
				{ "hello there", "hello there" },
				{ "crap", "c***"},
				{ "what is this CRAP?", "what is this C***?" },
				{ "scrap metal", "scrap metal" },
		});
	}

	@Test(timeout=100)
	public void testCase() {
		assertEquals("Censoring does not match", out, censor.censorMessage(in));
	}
}
