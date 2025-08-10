## Task 1 - Requirements

During the briefing in week 2, one of the requirements we discussed was that each post would need to support a large number of comments. These comments will be stored in order, based on the time at which they were posted. 

The project manager has recently formalised the specification for comment storage:
1. **(addition and deletion)** It must be possible to add comments to the data structure. It should be designed in such a way that it can be extended to also support deletion, but you aren't asked to program deletion today.
2. **(order-based retrieval)** Given a starting and ending timestamp, it must be possible to retrieve an Iterator containing all the comments posted between those timestamps.
3. **(performance)** Storage and retrieval must be highly performant, at a rate of at least 500 000 per second.
4. **(immutability)** Our implementation must be immutable. (We'll define immutability shortly!)
5. **(use of generics)** This data structure will be used to store posts and comments, and may be used more widely in the future. Therefore, our implementation must be able to store instances of any class.

The method signatures for these requirements have been written in the interface `SortedArray.java`. Basic JUnit tests for correctness have been written in `SortedDataEfficiencyTests`, as well as tests for the performance requirements in `SortedDataEfficiencyComparison.java`.

#### What is immutability?

An immutable data structure (or a class, more generally) is one that cannot be changed after it is created. This is typically achieved by marking the fields in that class as `final`. When an operation is invoked that would change the object, we instead return a copy of the object with the necessary modifications made.

For example, consider the following mutable implementation of a button:

```java
class Button {
	private int pressCount;
	public Button() {
		pressCount = 0;
	}
	public String toString() {
		return "Button pressed " + pressCount + " times.";
	}

	// This method mutates (changes) the object by altering the field pressCount.
	public void press() {
		pressCount++;
	}
}
```

A corresponding immutable implementation might look like:
```java
class ImmutableButton {
	private final int pressCount;
	public ImmutableButton() {
		pressCount = 0;
	}
	public String toString() {
		return "Button pressed " + pressCount + " times.";
	}
	
	// To make this method immutable, we instead return a new instance of Button with the field changed
	// The value of pressCount in *this* instance remains the same; only the new instance is different
	public Button press() {
		return new ImmutableButton(pressCount + 1);
	}
	private ImmutableButton(int pressCount) {
		pressCount = pressCount;
	}
}
```

Writing code that uses an immutable class also requires some changes. For example, the mutable button might be used like
```java
Button button = new Button();
button.press();
button.press();
button.press();
System.out.println(button.toString());
```

Since the immutable button returns the modified object, it's necessary to assign it back to the variable each time we call `press`:
```java
ImmutableButton button = new ImmutableButton();
button = button.press();
button = button.press();
button = button.press();
System.out.println(button.toString());
```

#### Why is immutability desirable?

There are both benefits and drawbacks to immutable classes.

Some of the benefits that are relevant to our application are:
- immutable objects can be confident about their own state
- greater persistent data safety, since if an instance is referenced in two separate locations, changes to one instance will not affect the other
- greater thread safety in concurrent environments, as multiple simultaneous calls to a function will not interfere with each other

The drawbacks relevant here are that:
- you may find the code a little more complex to write
- slight performance penalties, since we copy assign parts of the tree to new locations in memory even if they have not changed

In this case, it seems the project manager has decided that the benefits outweigh the drawbacks.

#### Your task

You don't need to write any code for this task, just understand the above information. It can be a lot to take in, so discuss with the people around you, or talk to your tutors.

[Next Task →](task2-implementation.md)