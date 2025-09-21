### Task 1 - Refactoring

#### The story so far

We asked an intern to develop a module for our social media application, centred around the ability to censor profanity and coarse language. We gave the intern a description of what features we wanted but no formal specification.

Ultimately, the intern delivered some code represented by the `censor` package. We wrote some unit tests, given in the class `CensorLogicTests`, and the fact that those test cases pass give us some confidence in the strength of the implementation. Summarising our test cases, we believe the following is the censor's behaviour:

- The censor's function is to replace any appearances of profanity in a string by asterisks (excluding the first letter):
```
hell or high water --> h*** or high water
```
- Additionally, the implementation is able to detect profanity even when obscured by spaces or other special characters:
```
Go to H3L l!!! --> Go to H** *!!!
```
- Conversely, if a string contains profanity as part of a larger safe word, nothing is censored:
```
hello there --> hello there
```
- Note that the first example (`hell or high water`) also contains `hello` as a substring if the space is ignored, but here the space's aren't ignored.

For the purposes of refactoring, the code's behaviour is authoritative and should be assumed to be correct (except in one buggy case expalined below).

However, if you look at the code itself, it's nearly incomprehensible, and of very poor quality. This is a big issue for us, because we want to extend the code but are not sure where to begin. As a result, we're asking you to refactor the code to improve its quality, with a few particular goals in mind, represented by the various test cases in `CensorDesignTests`.

#### Bug-fixing and enhancements

Do you remember how permitted words containing bad words should not be blocked? For example, `hello there` should not be censored even though it contains `hello`. While the `hello there` test case works exactly as expected, something strange happens when the program is given the string `hello` as input.

While refactoring, you'll gain a deep understanding of how the code works, allowing you to debug the module and squash this bug.

#### Removing code smells

One code smell we discussed in lectures is god (overly long) classes. These are problematic because they are likely to violate a particular SOLID princple (can you work out which one yourself?)

While the length of a class can be measured by a number of metrics, such as line count or character count, this test cases uses the size (in bytes) of the compiled classes. One benefit of measuring it this way is that comments, being stripped during compilation, do not contribute to the figure, so you can use as many as you want.

The test case `noGodClasses` then verifies whether or not any of the classes in the `censor` package exceed a particular size.

There are a few other design tests also centred around particular code smells. Can you tell which ones?

#### Adding design patterns

There are test cases that consider whether you have implemented the facade and template design patterns in the module. Of course, these are not objective improvements -- most discussions about code quality are subjective and involve tradeoffs between multiple different measures; such as code length, clarity, time efficiency, space efficiency, extensibility, genericisation, correctness, robustness, etc. -- but we ask you implement these two because it is our view that they clearly improve the clarity and extensibility of the code. Feel free to discuss or debate this point with your tutors.

The facade design pattern should be applied to the entire `censor` module. Further implementation details are left up to you.

The class `censor.CensorUsageDemo` contains four methods to generate four different types of censors, with different configuration and parameters. You will need to extend the code to implement these different features, and to improve modularity and extensibility you should use the template design pattern in the construction of instances of classes implementing `ICensor`. Once you've changed how the Censors are constructed, naturally you'll need to modify the methods and imports in `censor.CensorUsageDemo`. However, please don't change the signatures of these methods.

#### Your task

Modify the contents of the `censor` package and `censor.CensorUsageDemo` to improve its design and pass the `CensorDesignTests`.

The logic of the `censor` package should not be modified, except to fix the bug and to extend the features for different censors, as described above. Frequently run the `CensorLogicTests` to ensure that it continues to pass as you refactor. Submissions that do not fully pass the `CensorLogicTests` will receive zero.

Each test case in `CensorDesignTests` targeted at the points discussed in the section above. You have complete control over the architecture of the censor package, and may modify the method contents and imports in `censor.CensorUsageDemo`. Your only constraint is that, because you must not edit the tests, the name and signatures of `ICensor` must remain the same.

There are no other tasks this week.