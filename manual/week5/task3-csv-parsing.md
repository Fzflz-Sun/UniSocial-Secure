## Task 3 - CSV parsing

We'll also look at the middle stage of the architecture, which converts between a CSV file and an iterator of `String[]`.

#### Definition of CSV

This section deals with a precise definition of CSV. If you're already familiar with the format, feel free to skim.

A CSV file is composed of a set of entries, delimited by the entry separator (here we assume this is a newline `\n`). Each entry is composed of a set of fields, delimited by the field separator (here we assume this is a comma `,`). Each entry within the file must have the same number of fields.

For example, given the document
```cs
id,name,salary
1,Adam,90000
2,Hershel,80000
3,Juliet,75000
4,Nicole,120000
```
there are four entries, and each entry has three fields. The third field of the second entry is the string 80000 (note that each field is just a string, as CSV doesn't have a concept of data types).

One issue to consider is what happens when a field contains either the entry separator or field separator. For example, suppose Hershel's salary above was formatted as `$80,000`. This presents two problems, as the parser would think that the third field is `$80`, and the file would in fact be invalid because each entry does not have the same number of fields.

To rectify this, we introduce another special escape character (here we assume this is a quotation mark `"`). Any string that contains either the entry or field separator is surrounded by the escape character. With the above example, Hershel's entry would be written as
```cs
2,Hershel,"$80,000"
```

There is one further issue: what happens if a field contains the escape character? For example, if Juliet's name was `Juliet "July" White`, then it's not clear at all how this should be parsed. Here, the solution is to also surround the string in escape characters and to replace each escape character within the string with two escape characters. That is, we would have
```cs
3,"Juliet ""July"" White",75000
```

#### Implementation details

`CSVFormat` is a class that stores the details of a CSV schema. This class stores the information for a specific schema; that is, how many fields does each entry have, and what special characters are used.

`CSVReader` is a class that holds a Reader, a `CSVFormat`, and implements the Iterator design pattern (specifically, it iterates over `String[]`). When the `hasNext` method is called, you should check whether there are any entries remaining in the Reader that have not yet been parsed. When the `getNext` method is called, you should parse the next entry in the CSV to a `String[]` according to the above specification.

For example, with the above CSV file, we expect
- the first call to `getNext` returns a `String[]` containing {`1`, `Adam`, and `90000`}.
- the second call to `getNext` returns a `String[]` containing {`2`, `Hershel`, and `80000`}
- the third and fourth calls to `getNext` are similar.
- `hasNext` returns true as long as `getNext` has been called at most four times, and false otherwise.

`CSVWriter` is a class that holds a writer, a `CSVFormat`, and an iterator over `String[]`s. It basically does the inverse operation to `CSVReader`. Specifically, when the `writeAll` method is called, you should take entries from the iterator until it is empty. You should format each entry according to the above rules, and send it to the writer.

#### Your task

Implement both reading and writing CSV by completing the methods
- `hasNext` and `getNext` in `CSVReader`.
- `putHeader`, `putNext`, and `putFooter` in `CSVWriter`

Test cases are provided for both of these classes in `CSVReaderTests` and `CSVWriterTests`.

You may approach these methods in whatever order you find easiest, since they are independent of each other.

Please **do not** use external or dedicated libraries for this task. We want you to get some hands-on experience at managing the CSV format. (Generally speaking, in other assignments or in the exam, you may use the standard libraries unless stated otherwise.)

We recommend that you begin by assuming that all the fields you deal with do not contain any special characters (either the field separator, entry separator, or escape character). Once you have the basic task working, try and extend it to also work with special characters.

That's all for this week! Don't forget to ensure you get the mark for the lab by checking that you have gotten the green tick on the pipeline. Once you've gotten the green tick, congratulations! You have finished this lab.

[← Previous Task](task2-serialisation.md)