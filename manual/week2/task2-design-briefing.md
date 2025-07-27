## Task 2 - Design briefing

#### Introduction to the project

The project we're making is a generic chat forum. In terms of functionality, it will be akin to a stripped-down version of social media platforms like Discord or Reddit. Each user of this app can create posts and send messages on each post. (In Discord terms, posts and messages are like servers/channels and messages respectively. In Reddit terms, they are like posts and comments/replies respectively.)

Our overall timeline for the project will be as follows:

[project-timeline](img/project-timeline.png)

We'll focus on implementing a different part of the project each lab, meaning that our work will often be disconnected. Accordingly, we will use GitLab branches to develop each feature, and merge into the main branch once the feature is fully developed.

> *What happens if I miss a week?*
> The work done in each week will be independent of each other, so you will still be able to participate in labs if you miss one. However, since we don't release solutions, you won't have a working app at the end unless you complete each week.

There will be no labs in week 9, 11, or 12. The hackathons and escape room shown in the timeline are separate assessment tasks.

#### The parts of our application

The layout of a typical application might follow the following structure:
```
[ UI ] <-> [ frontend ] <----> [ backend ] <-> [ server ]
   (client-side)                      (server-side)
```
Note that the code running on the client's device (the frontend) is often a completely different application to the code running on the company's computers (the backend). For example, we may store the user's passwords (hashed) on our server-side infrastructure, but theses should not be exposed to the user.

However, for our proof of concept, we'll simply develop a single application. As long as we ensure our code maintains a high level of modularity, separating the frontend and backend code wouldn't be difficult.


#### Modelling our data

Our application is concerned with processing Users, Posts, and Messages. Each of these should be modelled by a separate class. In addition, because Posts and Messages have similar data, these can be extensions of an abstract class.

There are strong connections between each type of data here. For example, each Post has a User who authored it, and each Message has both a corresponding Post and User. However, there may be some situations in which these links are broken. For example:
- when a User deletes their account, we may still need to store the Message even though the User is deleted. Continuing to store the User's data may not be possible due to ethical or legal (GDPR) concerns.
- when we are loading data as the program is opened, we may load a particular Message before the corresponding Post has been loaded, so the Message's connection to a Post is temporarily disrupted.

Accordingly, instead of storing links between these classes directly, we will store a unique identifier. In Java, the typical method to implement this is using the UUID class. We will assign each of these types of data a unique UUID, and maintain large sets linking each UUID to its corresponding instance. This suggests that we need separate classes to hold each of these mappings for Users, Posts, and Messages. Because these classes will have very similar functionality, we should implement a single parent abstract class. We'll call these classes DAOs, which you'll learn more about when we discuss design patterns.

#### Accessing and modifying our data

We expect an important requirement for the application will be that we are able to access this data in order based on time. That is,
- we should be able to see a list of Posts in order from most recent to least recent activity, and
- we should be able to see a list of all the Messages on a Post, in order.

This suggests we should add this functionality to the PostDAO and Post classes for these two use-cases respectively. A natural way to maintain this sorted data might be to hold an array in each case, where we maintain sortedness whenever adding or removing from this array. But later, we'll see that, due to performance concerns, an array may not be the optimal choice. For the time being, we'll create an interface called SortedArray that explains the functionality we expect this to have. Consideration of how to best implement SortedArray can then be postponed.

We'll also need to keep persistent data later in the project. This means that we need functions to write all the data stored in memory to a local file, and another to read all the data from a local file. We'll make a decision later about how this data should be serialised (that is, how we can convert the data from our representation in-memory to something that can be stored). Indeed, we may want to support multiple methods of serialisation, so we'll set up an interface to serialize and deserialize an instance of data. Similarly, how data can be written to files and read from files is platform specific. The way we approach it for Java code running on a computer's operating system is very different to how we approach it for Android applications. Therefore, once again, we'll use an interface to model these two necessary operations. Hopefully, this modularity will allow us to transition from considering our application as a Java program to an Android application smoothly.

> This is a quick overview of the mini-projects you’ll be working on. You don’t need to grasp everything immediately, but take some time to familiarise yourself with how they’ll be implemented. Each mini-project will clearly outline the required tasks. Keep in mind that you’ll be building something more substantial than in previous introductory courses—combining concepts from both earlier studies and new topics from this course to create a meaningful piece of software.

Once you've read through all the information provided here, you're finished with this task.

[← Previous Task](task1-installations.md) | [Next Task →](task3-git-introduction.md)