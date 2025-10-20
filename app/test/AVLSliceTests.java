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
	@Test
	public void rollToLeftmost_thenFurtherLeftHasNoEffect() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{7,3,13,1,4,10,15}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(4);

		for (int i = 0; i < 10; i++) s.shiftBackward(1);
		assertEquals(java.util.Arrays.asList(1,3,4,7), s.getResult());

		for (int i = 0; i < 5; i++) s.shiftBackward(1);
		assertEquals(java.util.Arrays.asList(1,3,4,7), s.getResult());
	}

	@Test
	public void rollToRightmost_thenFurtherRightHasNoEffect() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{7,3,13,1,4,10,15}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(4);

		for (int i = 0; i < 10; i++) s.shiftForward(1);
		assertEquals(java.util.Arrays.asList(4,7,10,13), s.getResult());

		for (int i = 0; i < 5; i++) s.shiftForward(1);
		assertEquals(java.util.Arrays.asList(4,7,10,13), s.getResult());
	}

	@Test
	public void leftmost_thenForwardByOne_movesToSecondWindow() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{7,3,13,1,4,10,15}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(4);

		for (int i = 0; i < 10; i++) s.shiftBackward(1);
		assertEquals(java.util.Arrays.asList(1,3,4,7), s.getResult());

		s.shiftForward(1);
		assertEquals(java.util.Arrays.asList(3,4,7,10), s.getResult());
	}

	@Test
	public void rightmost_thenBackwardByOne_movesToSecondLastWindow() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{7,3,13,1,4,10,15}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(4);

		for (int i = 0; i < 10; i++) s.shiftForward(1);
		assertEquals(java.util.Arrays.asList(4,7,10,13), s.getResult());

		s.shiftBackward(1);
		assertEquals(java.util.Arrays.asList(3,4,7,10), s.getResult());
	}

	@Test
	public void sliceLongerThanTree_usesWholeInorder_andShiftsNoOp() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{7,3,13,1,4,10,15}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(10);

		assertEquals(java.util.Arrays.asList(1,3,4,7,10,13,15), s.getResult());

		s.shiftForward(3);
		assertEquals(java.util.Arrays.asList(1,3,4,7,10,13,15), s.getResult());
		s.shiftBackward(3);
		assertEquals(java.util.Arrays.asList(1,3,4,7,10,13,15), s.getResult());
	}

	@Test
	public void emptyTree_sliceEmpty_andShiftsNoOp() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(5);

		assertEquals(java.util.Collections.<Integer>emptyList(), s.getResult());
		s.shiftForward(3);
		assertEquals(java.util.Collections.<Integer>emptyList(), s.getResult());
		s.shiftBackward(3);
		assertEquals(java.util.Collections.<Integer>emptyList(), s.getResult());
	}

	@Test
	public void duplicates_areContiguousAndScrollable() {
		// inorder = [2,3,3,5,5,5,7,8], k=4
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{5,3,7,3,5,5,8,2}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(4);

		for (int i = 0; i < 10; i++) s.shiftBackward(1);
		assertEquals(java.util.Arrays.asList(2,3,3,5), s.getResult());

		s.shiftForward(2);
		assertEquals(java.util.Arrays.asList(3,5,5,5), s.getResult());

		s.shiftForward(1);
		assertEquals(java.util.Arrays.asList(5,5,5,7), s.getResult());
	}

	@Test
	public void rollingManySteps_stopsAtBoundaries_matchesFirstOrLastK() {
		java.util.Comparator<Integer> comparator = Integer::compareTo;
		sorteddata.avltree.AVLTestBuilder<Integer> builder = new sorteddata.avltree.AVLTestBuilder<>(comparator);
		sorteddata.avltree.AVLTree<Integer> t = builder.getTree();
		for (int v : new int[]{7,3,13,1,4,10,15}) t.insert(v);
		sorteddata.avltree.AVLTreeSlice<Integer> s = t.slice(3);

		for (int i = 0; i < 50; i++) s.shiftBackward(1);
		assertEquals(java.util.Arrays.asList(1,3,4), s.getResult());

		for (int i = 0; i < 50; i++) s.shiftForward(1);
		assertEquals(java.util.Arrays.asList(10,13,15), s.getResult());
	}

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
