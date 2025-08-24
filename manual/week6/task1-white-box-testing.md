### Task 1 - White-box testing

#### AVLIterator specification

Look at the class `AVLIterator`.

This class implements the Iterator design pattern for an in-order traversal over an AVL tree. Recall that, for any binary search tree, in-order traversal corresponds to traversing the nodes in ascending order.

The parameters of the iteration are passed as parameters to `AVLIterator`'s constructor:
- `begin` represents the value from which the search should begin. The search is inclusive of this node (that is, the first call to `getNext` will return `begin` if it exists within the tree).
- `root` is the root node of the tree over which the iteration occurs
- `comparator` gives the order used for the binary search property that the AVL tree satisfies
- `count` represents the maximum number of nodes the iterator should return. If the end of the traversal is reached before `count` nodes have been returned, the iteration finishes early.
- `backwards` determines the direction that the iterator should search. If `false`, it goes forwards through the tree; if `true`, it goes backwards.

The two other public methods of `AVLIterator` are `hasNext` and `getNext`, which are implemented according to the definition of the Iterator design pattern.

#### What's the problem?

This class is already on the program's critical path. In particular, when we write persistent data to disk, we need to iterate over each element in the Data Access Objects storing the Users, Posts, and Comments. Since these are being stored in AVLTrees, the AVLIterator is used for this purpose.

However, the logic represented in this class is quite complex, and the developer who wrote the class didn't provide adequate documentation. Therefore, the project manager is concerned there may be bugs within this class. Because this class is related to important aspects of the program, a bug here could cause data corruption or other disastrous consequences.

Therefore, you have been asked to write some test cases to give the team confidence in the program.

#### Your task

Within the class `AVLIteratorTests`, write a set of white-box test cases that achieve 100% branch coverage across every method in the class `AVLIterator`.

- It is important that you curate an small set of test cases, instead of stress testing the class. Therefore, `AVLIterator` should be invoked **at most 20 times** throughout your test cases. An invocation is defined as a call to either the constructor, `hasNext`, or `getNext`. (Because the other methods are private, we do not count them as invocations.)

- If you can't remember the definition of branch coverage, check the lectures.

- Your test cases should be written using JUnit4 with proper annotations and code style.

- Do not assume that `AVLIterator` contains a bug, and do not assume that it is bug-free. The purpose of your test cases are to find bugs. In particular, if you're trying to work out the correct expected value for a test case, don't just run `AVLIterator` to find it out.

- In order to check whether your test cases satisfy these requirements, commit and push your work to the CI, and look at the job output.

[Next Task →](task2-black-box-testing.md)