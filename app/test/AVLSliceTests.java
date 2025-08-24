import sorteddata.avltree.AVLTestBuilder;
import sorteddata.avltree.AVLTree;
import sorteddata.avltree.AVLTreeSlice;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.*;

import static junit.framework.TestCase.assertEquals;

@RunWith(Parameterized.class)
public class AVLSliceTests {
	/*
	This code uses JUnit's parameterised unit testing to run your bank of test
	cases against eleven different implementations. On your local machine, none
	of your test cases will pass (since) the AVLTreeSlice implementation provided
	is just dummy code, regardless of the version number. However, on the CI,
	your test cases will be run properly, and once this task is complete, only
	one of the versions should pass.

	If you refer to the test cases from last week, they also used parameterised unit
	testing to simplify a long bank of similar test cases and reduce code duplication.
	Parameterised unit testing has a number of purposes.

	Please do not edit this template code, or the CI will have unpredictable results.
	 */
	@Parameterized.Parameters(name = "Version {0}")
	public static Collection<Object[]> data() {
		return Arrays.asList(new Object[][] {
				{0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}, {8}, {9}, {10}
		});
	}

	@Parameterized.Parameter
	public int version;
	@Before
	public void before() {
		AVLTreeSlice.setVersion(version);
	}

	// Please do not edit the code above this line.

	// TODO: Write your test cases below this line.

	/**
	 * This is an example test case to give you some inspiration.
	 * You may complete this test case according to the given TODO,
	 * or delete it -- the choice is yours.
	 */
	@Test(timeout=100)
	public void exampleTest() {
		AVLTestBuilder<Integer> builder = new AVLTestBuilder<>(Comparator.<Integer>naturalOrder());
		builder.setTreeRoot(builder.make(5, builder.make(2), builder.make(8)));
		AVLTree<Integer> tree = builder.getTree();

		// TODO Take a slice from this tree, and check its contents...
	}

	/**
	 * As a hint, don't forget about this syntax. This test case will pass
	 * if and only if the code inside raises an ArithmeticException at some
	 * point. If no exception is raised, the test case fails.
	 */
	@Test(timeout=100, expected = ArithmeticException.class)
	public void hintExceptionTest() {
		int y = 5 / 0;
	}

}
