## Task 1 - Licensing

Software projects, both in open-source and closed-source, typically indicate their license somewhere within the codebase. This ensures that any distribution of the source code, for example by taking a clone of a GitHub project, will automatically have the license terms.

Some projects will do this with a file in the repository. For example, take a look at [VLC Media Player's GitHub repository](https://github.com/videolan/vlc/tree/master) and try to work out which file contains its license. You don't need to go searching through the directories; it's at the base level of the repository.

Other projects choose to put the terms (or a reduced form) at the header of each individual file. This has some benefits, like making the separation of licenses clearer when different parts of a project use different licenses, but is also recognised as a common occurrence for developers.

Spend a minute thinking about the following question: if you don't put any license in your codebase, what terms apply to it? How does copyright work in this case? If someone else obtains your code, what can they do with it, and what can't they do?

#### Your task

Choose an license to apply to this miniproject. You might want to research about some different licenses online, for example with Github's [choose a license](https://choosealicense.com/) tool.

Once you've decided on an appropriate license, find its terms online and copy-paste these terms into the file `app/LICENSE`. Sometimes, a project might only give the name of the license and an external link to the text, but for this task, please use the full text.

> You aren't required to actually license your code for this task. If you want to retain it as a completely closed-source project, feel free to add a comment to the top of the license file stating that this choice of license is for demonstrative and educational purposes only, and does not actually apply.

There is one complication we will consider: let's assume that the class `app.test.CensorDesignTests` contains code adapted (with minor changes) from [the answer to this StackOverflow question](https://stackoverflow.com/questions/40171330/junit4-with-parameterized-test). You will need to investigate which license the code in this answer is published under, and ensure that your choice of license is compatible.

You might also choose to license different parts of your project under different terms, either to comply with the above restriction, or for other reasons. In this case, include all the licenses in the `app/LICENSE` file, and remember to indicate which license applies to which part.

Once you commit your work, the CI will check whether your choice of license is reasonable. It doesn't guarantee correctness, but getting the CI to pass for this task is sufficient to get the marks for this task.

[Next Task →](task2-ethics.md)