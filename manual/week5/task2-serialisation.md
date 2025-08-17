## Task 2 - Serialisation

Recall from our discussion before that serialisation is the final phase of the pipeline, where we construct each entry from an array of strings. This is the part of the pipeline that differs for each class we want to persist.

We therefore have three classes, `UserSerializer`, `PostSerializer`, and `MessageSerializer`, all of which implement the same interface. Two of these, `PostSerializer` and `MessageSerializer`, have already been implemented, so you can get an idea of how this works.

We said before that we would have to answer two specific questions for each class:
- how do we convert non-string fields to a string?
- in what order do we store the fields?

These are questions that must be answered by the developer on a case-by-case basis, depending on their needs (How precious is storage space? How important is data readability? How important is error recovery?). Because the User class is quite simple, these questions and concerns may be trivial, but it's worthwhile to consider them regardless.

#### Your task

Decide on an appropriate schema to convert between `User`s and `String[]`s. Then, in `UserSerializer`, implement `serialize` and `deserialize`.

After completing these implementations, the `UserSerializerTests.java` should all pass.

[← Previous Task](task1-architecture.md) | [Next Task →](task3-csv-parsing.md)