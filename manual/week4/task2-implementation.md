## Task 2 - Implementation

Just as a reminder, our five requirements are:
1. addition and deletion
2. order-based retrieval
3. performance
4. immutability
5. use of generics

These requirements seem like they should be quite easy to work with, so what's the problem?

#### The story so far

A junior developer was first assigned to work on this part of the project. Looking at these requirements, he thought an ArrayList would be a suitable data structure. From this, he developed the implementation `SortedArrayList.java`.

While the developer's implementation met requirements 1, 2, and 5. However, it failed at achieving either requirement 3 or 4. Run the `SortedDataEfficiencyComparison` class (it's within the `test` folder, but isn't a JUnit test class) for yourself to see just how slow the ArrayList is at processing large batches of data.

Ultimately, an ArrayList is an unsuitable choice of data structure. For example, if we need to insert an element at the start of the list, Java internally moves every other element of the list to the next index. When the list is long, this is an expensive operation.

You have now been assigned to try and use your knowledge of software engineering to design a suitable solution.

First, you considered a basic binary tree, as implemented in `BSTree.java`. This satisfied requirements 1, 2, 4, and 5, but was still unable to meet the performance requirements.

There's a simple reason for this: in a typical use case, items will be added to the right-hand side of the tree, because the timestamps will typically be in ascending order as the server receives requests to add new messages. If we use a standard binary tree, it is likely that our tree will be mostly degenerate, limiting the performance gains we can expect to obtain from a binary search tree.

Therefore, it seems necessary that we will need to use some kind of self-balancing tree to avoid this situation. We'll implement an AVLTree today. We've provided a skeleton for an AVLTree by copying all the code from the BST implementation. You will need to implement the self-balancing capabilities.

#### Your task

Your task is to complete the following aspects of the implementation in `AVLNodeFilled.java`:

- set the `balance` factor in the constructor
- write the `leftRotate` and `rightRotate` methods
- write the `insert` method

in accordance with the requirements above and the definition of an AVL tree.

You are not expected to implement `delete` in this lab, but you can try it if you have some time left over, or if you are interested.

Once these functions are implemented properly, the `AVLTreeTests` should all pass. The `SortedDataEfficiencyTests` tests should also pass **when run on your AVL Tree implementation** but not on the other implementations of `SortedData`. You may refer to `SortedDataEfficiencyComparison` for further analysis of your implementation's efficiency.

#### Advice

If you can't find these files in IntelliJ, make sure you've pulled the files from the upstream repository to your fork.

We recommend that you begin by familiarising yourself with the available code. Since `insert` will depend on the other methods, you should probably leave `insert` to last.

If you can't remember how these methods should work, you may want to refer back to the lecture recording or slides.  You could also try to write out various cases for insertion or deletion on a piece of paper. You can check your working out using an [online visualiser](https://www.cs.usfca.edu/~galles/visualization/AVLtree.html).

While you are permitted to add helper fields or methods to the `AVLNodeFilled` class, we don't expect additional fields or methods to be necessary this week. If you think this is crucial for your solution, you might have some misconception in your thinking.

That's all for this week! Don't forget to ensure you get the mark for the lab by checking that you have gotten the green tick on the pipeline. Once you've gotten the green tick, congratulations! You have finished this lab. 

[← Previous Task](task1-requirements.md)