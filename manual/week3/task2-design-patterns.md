## Task2 - Design patterns

The code that has been added corresponds to the model of our project. There are classes that represent individual `User`s, `Post`s, and `Message`s, and some classes that manage and manipulate this data.

You should have a skim through the code to understand what everything is doing, and how the project is structured. Like a real project, some parts of the code are well-documented, while others are not.

#### Your task

There are four parts of the code provided for this week that have not yet been implemented. In each case, you must implement them in accordance with an appropriate design pattern.

For each part of the task, a test case suite is provided. Use these tests to gain confidence in your implementation.

###### Part 1
Implement the `getInstance` function of the `UserDAO` class such that only one instance of the `UserDAO` class can be created, in accordance with the Singleton design pattern.


###### Part 2
The `UserDAO` class extends the `DAO` interface, meaning that inherits the functionality of the DAO Interface's methods, such as `insert` and `get`.

However, the UserDAO should only interact with these methods indirectly. Implement the `login` and `register` functions within `UserDAO`, according to the formal specification given in javadocs, by interfacing with the DAO methods.

###### Part 3
Look at the `StateManager` class. While the `register` and `logout` methods have been completed in accordance with the state design pattern, you still need to program the `login` method.

It is recommended that you refer to the existing methods in the `userstate` package to gain ideas about how this implementation could work in tandem with the State design pattern.

Note that, specifically for this part of the task, you may modify any class or interface within the `userstate` package by adding publically-accessible helper methods. PLease do not create new classes or rely on your created methods outside of this task, as it may lead to compilation errors on the CI.

###### Part 3
Implement the `getAllMessages` function in the `PostDAO` class in accordance with the Iterator design pattern.

The iterator must yield all messages across all the posts stored within the PostDAO. They may be returned in any order, but all must be returned exactly once.

#### Advice

Some of the design patterns used here are already implemented in different parts of the provided code. Read through **all** the provided code to get some ideas about how to do this.

You may want to add helper functions or fields in other classes to support your implementation. For this week, this is allowed, as long as the files you are editing are listed as assessable in the [Introduction](introduction.md).

Don't forget to ensure you get the mark for the lab by checking that you have gotten the green tick on the week 3 pipeline. Once you've gotten the green tick, congratulations! You have finished this lab; see you next week!

[← Previous Task](task1-setup.md)