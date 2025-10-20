import sorteddata.avltree.AVLTestBuilder;
import sorteddata.avltree.AVLTree;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import org.junit.runners.MethodSorters;

import java.util.Comparator;
import java.util.Iterator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(JUnit4.class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class AVLIteratorTests {
	/**
	 * This is an example test. You should definitely look at AVLTestFactory to see
	 * how we produce the trees to test (and for an explanation as to why we don't
	 * rely on the AVLTree class). You may remove or modify this test case as you wish,
	 * and add as many other test cases as you wish, provided you stay within the 20
	 * function call limit.
	 */
//	@Test(timeout=100)
//	public void exampleTest() {
//		AVLTestBuilder<String> source = new AVLTestBuilder<String>(Comparator.naturalOrder());
//		source.setTreeRoot(source.make("banana",
//				source.make("apple"),
//				source.make("cherry")));
//		AVLTree<String> tree = source.getTree();
//
//		Iterator<String> iterator = tree.getRange("apple", 5, false);
//		assertTrue("Iterator was empty", iterator.hasNext());
//		assertEquals("Iterator did not output starting element", "apple", iterator.next());
//		// TODO: modify (or delete) this test case as you please
//	}

	// TODO: write your other test cases here
	private AVLTestBuilder<String> newBuilderS() {
		return new AVLTestBuilder<String>(Comparator.naturalOrder());
	}
	private AVLTestBuilder<Integer> newBuilderI() {
		return new AVLTestBuilder<Integer>(Comparator.naturalOrder());
	}

	/** Build 3-node perfect BST:
	 *        banana
	 *       /      \
	 *    apple    cherry
	 */
	private AVLTree<String> abcTree() {
		AVLTestBuilder<String> b = newBuilderS();
		b.setTreeRoot(b.make("banana", b.make("apple"), b.make("cherry")));
		return b.getTree();
	}

	// T01: Empty root -> hasNext() false (empty-stack branch in hasNext)
	@Test
	public void t01_empty_forward_hasNextFalse() {
		AVLTestBuilder<String> b = newBuilderS();
		b.setTreeRoot(b.empty());
		Iterator<String> it = b.getTree().getRange("k", 5, false);
		assertTrue(!it.hasNext());
	}

	// T02: Non-empty but count==0 -> hasNext() false (count branch in hasNext)
	@Test
	public void t02_nonEmpty_countZero_hasNextFalse() {
		Iterator<String> it = abcTree().getRange("apple", 0, false);
		assertTrue(!it.hasNext());
	}

	// T03: Forward from min; cover next() leaf(no right) and has-right-child paths
	@Test
	public void t03_forward_fromMin_twoSteps_coverLeafAndHasRight() {
		Iterator<String> it = abcTree().getRange("apple", 10, false);
		assertEquals("apple",  it.next());
		assertEquals("banana", it.next());
	}

	// T04: Backward begin at "banana": first pop has LEFT child (apple) -> covers "has-left" path
	@Test
	public void t04_backward_fromBanana_hasNextTrue_thenHasLeft() {
		Iterator<String> it = abcTree().getRange("banana", 10, true);
		assertTrue(it.hasNext());
		assertEquals("banana", it.next());
	}

	// T05: Forward begin strictly between nodes (banana < begin < cherry) -> successor is cherry
	@Test
	public void t05_forward_beginBetweenNodes_getSuccessor() {
		Iterator<String> it = abcTree().getRange("be", 1, false);
		assertEquals("cherry", it.next());
	}

	// T06: Backward begin below min -> descend left to empty stack => hasNext() false
	@Test
	public void t06_backward_beginBelowMin_hasNextFalse() {
		Iterator<String> it = abcTree().getRange("aardvark", 5, true);
		assertTrue(!it.hasNext());
	}

	// T07: Single-node, backward: pop a node with NO left child (backward leaf case in next)
	@Test
	public void t07_single_backward_leaf_noLeftChild() {
		AVLTestBuilder<Integer> b = newBuilderI();
		b.setTreeRoot(b.make(10));
		Iterator<Integer> it = b.getTree().getRange(11, 5, true);
		assertEquals(Integer.valueOf(10), it.next());
	}

	// T08: Exercise next() when count has just been exhausted (count>0 branch false)
	@Test
	public void t08_forward_countExhausted_nextStillReturns_secondCallCoversCountLeBranch() {
		Iterator<String> it = abcTree().getRange("apple", 1, false);
		assertEquals("apple",  it.next());
		assertEquals("banana", it.next());
	}

}
