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
	@Test(timeout=100)
	public void exampleTest() {
		AVLTestBuilder<String> source = new AVLTestBuilder<String>(Comparator.naturalOrder());
		source.setTreeRoot(source.make("banana",
				source.make("apple"),
				source.make("cherry")));
		AVLTree<String> tree = source.getTree();

		Iterator<String> iterator = tree.getRange("apple", 5, false);
		assertTrue("Iterator was empty", iterator.hasNext());
		assertEquals("Iterator did not output starting element", "apple", iterator.next());
		// TODO: modify (or delete) this test case as you please
	}

	// TODO: write your other test cases here

}
