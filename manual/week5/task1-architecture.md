## Task 1 - Architecture

#### The format

When deciding to persist data, the most important question is how will it be stored. We've looked at a number of data formats -- CSV, JSON, XML, Serialization, and bespoke formats -- and we will also need to specify a schema within that format.

Our model has three types of data: Users, Posts, and Comments. Today, we'll serialize all three types of data, using CSV each time. There are several reasons for this choice of format.
- Our data has a simple structure, and does not include arrays or dictionaries. Each instance of a class also has a fixed number of fields. These requirements are all supported by CSV.
- CSV is generally easier to deal with, from the programmer's point of view, than XML or JSON.
- CSV has a low memory cost, both in terms of overhead and per-element storage. Since we expect to store large amounts of comments, this may be relevant.
- Using a single format for all three different classes means you don't have to write as much code.

One limitation of CSV may be relevant:
- CSV is not easily extensible. For example, if we added another field to the `Comment` class, we would need to update all the existing data entries to include this change.

The schema is generally speaking different for each class. We'll just convert each field to a string, and then put those fields in some order as our schema. The CSV delimiters will be the standard choices, with `,` separating fields, `\n` separating entries, and `"` escaping entries where necessary.

Deciding how non-string fields are converted, and the order of fields, can be considered later.

#### The architecture

Let's consider the overall architecture we will use for dealing with persistent data.

![Lifecycle diagram](img/persistent-data-architecture.png)

On the left, we deal with reading the data from the disk, and writing it to the disk. The details of this operation are dependent on your operating system. Fortunately, Java can handle this internally, so the interface we access is quite simple. However, when we move to using Android, where reading and writing files involves a more complicated process, since we have to deal with the Android OS. We've provided a simple implementation that will work across most desktop operating systems, so you shouldn't have to modify this.

In the middle, we convert the unstructured CSV data into structured arrays of strings. In particular, each newline-separated entry in the CSV file corresponds to a single array of strings.

Finally, on the right, we convert between the `String[]` and instances of a particular class. For each class `X` we want to serialize and deserialize, we will create one class implementing `ISerializer<X>` and write the corresponding methods to convert between a `String[]` and a `X`.

Why is it beneficial to implement the persistent data module in this way?
- If one of the steps changes, for example, in the future, when we need to substitute the standard file reading for Android file reading, the other classes do not need to be modified. This is an instance of the Template design pattern.
- To allow this system to manage multiple classes' persistent data, as indeed we are doing, we only need to implement subclasses of `ISerializer`. This reduces code duplication because the other parts of the code do not need to be adjusted.
- This code is inherently uncoupled because the classes and packages used in each of the three steps are completely independent. This makes development and testing significantly easier.

#### Your task

You don't need to write any code, just understand the above information. The future tasks will deal with implementing the specifics of the above architecture, so it's crucial you understand the big picture first.

[Next Task →](task2-serialisation.md)