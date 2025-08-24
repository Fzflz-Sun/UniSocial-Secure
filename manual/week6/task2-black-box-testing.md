### Task 2 - Black-box testing

A slice of a linear data structure is defined as a subsection between two indices. For example, given the array `[9, 3, 5, 8, 2, 6]`, two possible slices of it are `[3, 5, 8, 2]` and `[8, 2, 6]`. Something like `[9, 5]` is not a slice because it's not a contiguous section of the array.

A slice of a binary search tree is defined similarly, as a subsection of its in-order traversal between two indices. For example, given the tree
```
     7
   /   \
  3     13
 / \   / \
1   4 10  15
```
one of its slices is *S* = `[3, 4, 7, 10]`.

#### AVLSlice specification

An instance of `AVLSlice` holds a slice of an AVL tree of a particular size, which is passed to the constructor. The above example is a slice of size 4.

An `AVLSlice` is either in the 'unpinned' or the 'pinned' state. What these states mean is defined later. Upon creation, an `AVLSlice` begins in the pinned state.

An `AVLSlice` can also be scrolled either forwards or backwards by a particular distance, which shifts the elements in the slice along while maintaining its length.
- If shifted forward by one, *S* would be `[4, 7, 10, 13]`.
- If shifted backward by one, it would be `[1,3,4,7]`.

Shifting forward/backward by *n* units is equivalent to shifting forward/backward by one unit *n* times.

Shifting a slice beyond the edge of the tree has no effect.

Additionally, when *S* is shifted forward all the way into (beyond) the end of the list, it moves into the 'pinned' state. Specifically, *S* must not be able to shift the full distance requested to move into the 'pinned' state. When *S* is shifted backward, it moves into the 'unpinned' state.

An `AVLSlice` reacts to updates to the tree by including newly-added elements if they lie within the slice. For example, if `11` is added to the tree above, 11 will be added to *S*. But because the slice is of a fixed size, either `3` or `13` must be removed. Which one is removed depends on the slice's state:
- when unpinned, the first element in the slice is kept, and so the final element is removed. For the above example, *S* becomes `[3, 4, 7, 11]`.
- when pinned, the final element is kept. For the above example, *S* becomes `[4, 7, 11, 13]`.

One edge case occurs when the tree is smaller than the slice's size. In this case, the slice contains all the elements in the tree. Once enough elements are added so that the tree is bigger than the slice, it removes elements from the slice in accordance with its state.

#### What's the point?

If you've ever used a social media app with a chronological wall, or a chat interface, the content that you see is probably given by a slice.

As you scroll downwards, new content is loaded chronologically, but to avoid wasting your device's memory, old content is deloaded from the top, and vice-verse. If a post is received, it can be inserted at an appropriate place in the wall in realtime.

> *How exactly does this correspond to a slice?*
> The behaviour above corresponds to scrolling forward through a slice in the pinned state. Think for a minute about how each element in the above specification corresponds to this real-world application.

When we implement the UI for our application, we will use slices for exactly this purpose.

Obviously, implementing a class satisfying this specification would be quite difficult. In fact, your boss gathered eleven different implementations from a variety of sources:
- some were written by other employees
- some were found online with appropriate licenses
- some were composed by generative AI

However, the boss has found that all the implementations gave different results. Indeed, only one of the eleven implementations is actually correct.

#### Your task

The class `AVLSliceTests` contains a setup for parameterised testing on eleven different implementations of the above specification.

You must write test cases within this class to eliminate all ten incorrect implementations. Formally:
- the correct implementation should pass all test cases.
- each incorrect implementation should fail at least one test case.

In black-box testing, developers write test cases without looking at the exact implementation. For this reason, we haven't provided the eleven implementations in this week's release. Instead, when you commit and push to the CI, you'll be able to see a report of which test cases succeeded, and which ones failed.

That's all for this week! Don't forget to ensure you get the mark for the lab by checking that you have gotten the green tick on the pipeline. Once you've gotten the green tick, congratulations! You have finished this lab.

[← Previous Task](task1-white-box-testing.md)