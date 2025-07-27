## Task 3: Git introduction

> *I'm already a Git master. Do I still have to do this?*
> If you already have experience with all the topics discussed below -- the most complicated one is probably branches -- then you can afford to just skim it. But you may still find it worthwhile to go through the exercise and brush up on your skills.

Git is a distributed version control software used widely in academia and industry.

There are various reasons we need version control software, but it boils down to the fact that whenever you are programming, progress is not a straight line:

- You may spend some time writing code that ultimately does not help you solve the problem you were trying to solve, and need to revert to an earlier version.
- In a team project, multiple members may write code in different parts of the application simultaneously.
- If an assignment repository is changed after you have started working on your solutions, you will need to incorporate the changes into your solutions.

Version control is a solution to these problems. However, it can be a difficult skill to learn due to its intricacies and complexities. Take this opportunity to get to understand Git a little better, and help your classmates when they get stuck.

If you're already familiar with the material covered below (repositories, committing/pushing, branches, and pulls), feel free to just skim through this task.

#### Repositories, forks, and clones

A **repository** is a group of files and folders that is tracked by Git. The `comp2100-lab-01` repository you are looking at currently is one such repository. In order to write your solutions to the lab privately, you will need to create a fork of this repository. **Forking** is an operation that creates a copy of a repository with the same contents. It also keeps a link to the original repository so that changes to the original may be incorporated in the fork.

Let's create a fork now.

In the top-right of the web UI, click on the button labelled *Fork*. Be careful when configuring your fork:
- Do not change the project name or project slug.
- Under project URL, set it to your personal namespace (so something like `https://gitlab.cecs.anu.edu.au/uXXXXXXX`).
- Include all branches.
- Make the visibility level Private. (Allowing other students to see your work may be an academic integrity issue!)
Now press Fork.

The UI will redirect you to your newly created fork. Note that the URL has changed from `https://gitlab.cecs.anu.edu.au/comp2100/labs/comp2100-lab-01/` to `https://gitlab.cecs.anu.edu.au/uXXXXXXX/comp2100-lab-01`.

You can also create a new project directly from the GitLab web interface. In order to avoid destroying the structure of this project, we'll use our own for the remainder of the exercise. To do this:

- From the [GitLab homepage](https://gitlab.cecs.anu.edu.au/), press *New project*, then *Create blank project*.
- Name the project whatever you want (we recommend something sensible like `comp2100-git-exercise`).
- Like before, set it to your personal namespace.
- Set the visibility level to Private.
- Unselect *Initialize repository with a README*.
Now press *Create project*.

Currently, the files in your new project are stored on the ANU's servers. By **cloning** this repository, we can get a copy of these files onto your computer. On the homepage of your fork, under the *Code* dropdown, copy the URL under *Clone with HTTPS*. It will probably look like
`https://gitlab.cecs.anu.edu.au/uXXXXXXX/comp2100-git-exercise.git`. Make sure you are cloning your fork, not the original repository! Next, in IntelliJ, select *File > New > Project from Version Control*. Paste the URL you got before, and choose where your files should be stored locally, then press *Clone*.

> *Check your understanding of forks and clones!*
> Later this semester, you will undertake a group project to develop an application. Suppose you are provided a base project with the expected file layout. Would it make sense to fork this project once per group, or once per person? What about cloning: will you clone this project once per group, or once per person?

#### Adding files, committing, and pushing

Now let's look at the Git workflow as you develop your program.

In IntelliJ, create a new file in the root of your repository. Right click on the root folder (*comp2100-git-exercise*) and select *New > File*. Let's call it `test.txt`.

You will be asked whether this file should be **added** to Git. We will *Add* it.

Why does IntelliJ ask this? It's because Git will not necessarily track every file in your clone. Why might you not want a file to be tracked? For example, if it contains private credentials for a service. Alternatively, there are configuration files that may be created by your IDE. Since different users have different settings, these should be kept only on your local clone.

Type something into `test.txt`. Notice that in the GitLab UI, your fork does not show the newly created file. Let's get it there. First, we will **commit** our changes through the *Git > Commit* menu. Make sure your `test.txt` is included in the commit, and give a descriptive message describing your changes, then *Commit*.

![Status diagram](img/git-push1.png)

Let's look at the situation of this repository. The initial commit is on both GitLab's servers and your computer, but the new commit is just on your computer. There are also some labels pointing to these commits. First, `HEAD` is the current state of files locally. Because you see the changes made to `test.txt` locally, this implies `HEAD` is at the most recent commit. `main` and `origin/main` are branches, which we'll define later, but you may think of them as pointers that reference a particular commit.

For the time being, let's **push** our changes so they are reflected on GitLab's servers. In IntelliJ, select *Git > Push* and then confirm your *Push*. This has two effects:
- it uploads your commits (in this case, just one commit), and the changes made within, to GitLab servers.
- it asks GitLab to move the branch `origin/main` to the same position as your `main` branch.

Here is the expected behaviour of this push operation:

![Status diagram](img/git-push2.png)

Now, if you reload the web UI for your fork, you should see your changes reflected there. Of course, the earlier commit still exists; you can see it by clicking **History** in the GitLab UI. Check that earlier commit and make sure it *doesn't* have your `test.txt` file, whereas the new commit does.

Now, repeat this process. Make some further changes to `test.txt`, and *Commit* and *Push* your changes, then ensure they are reflected on GitLab. If you get stuck, ask the person sitting next to you.

You've now seen the operations **commit** and **push** and hopefully understand the difference between them.

> *Why are committing and pushing separate operations?*
> You've probably seen the *Commit and push* button in IntelliJ, and we've always performed these operations together. Indeed, you will normally push after committing. But can you think of a situation where you would want to commit your work without pushing it? Discuss with others in your lab session.

One important mantra for this course is: **commit and push frequently**! If you have work locally, but have not committed and pushed it, we can't mark it, because the GitLab servers don't know about it. There are very few downsides to frequently commiting your work, and pushing whenever it compiles, but many advantages.

#### Conflicting changes

In IntelliJ, open the *Git > Show Git Log* menu. This shows similar information to the Git UI's *History* tab, but in a different format. Right-click on your first commit, and select *Checkout Revision*. Notice that the changes you made in your second commit are gone. This is exactly what **checkout** does: it moves your `HEAD` (remember, that's the status of your local files) to a different commit. This is the current status of the Git repository. Note that the server doesn't know or care where your `HEAD` is:

![Status diagram](img/git-branch1.png)

Now, in IntelliJ, select *Git > New Branch*. Call it `other`, and ensure *Checkout branch* is selected. We've just created a new marker to point to our current commit. Here's what the current status is:

![Status diagram](img/git-branch2.png)

So, on this new branch, let's make changes to `test.txt` for a third time, then commit and push these changes. Now, the repository looks like:

![Status diagram](img/git-branch3.png)

Okay, so now there are two different branches, each pointing to a different commit. Both branches have the changes made in the first commit, but they also have separate changes that the other doesn't have. Let's try and combine these two branches back into one with the **merge** operation:

1. In IntelliJ, checkout the main branch by selecting *Git > Branches > Local > main > Checkout*.
2. Ensure this worked by looking at the contents of `test.txt`. Does it match what you expect?
3. Select *Git > Merge*, and change the options as necessary to make the command `git merge other`.
4. Press *Merge*.

Did you get a merge conflict? (You should have!) This is because there are different changes in the the different versions of the `test.txt` file. We can choose whether we want to use one version of the file, the other version, or combine both sets of changes. We will do the latter, by clicking the *Merge* button.

IntelliJ should open a new window. The versions of `test.txt` on each of the two branches are in the panels on the sides, and the result is in the middle. Use the arrow buttons between the columns to incorporate both changes, then press *Apply*.

Once processed, check in the *Git > Show Git Log* menu in IntelliJ. Notice that merging has actually created another commit automatically, probably called something like `Merge branch 'other'`. Even though this merge created a commit, it hasn't been pushed, so push it. Check the status of the repository on the GitLab UI. Does it match what you expect? You can also view the layout visually by using the *Code > Repository graph* in the sidebar of the GitLab UI. For completeness, here's what the status of the repository is now:

![Status diagram](img/git-branch4.png)

Branches are useful because they allow independent development on different parts of a project. If all the work happens on one branch, you will run into conflicts very frequently. Additionally, branches allow for reversion of one part of the project if something goes wrong without reverting unaffected parts.

> *Check your understanding of merging branches!*
> When merging, we merged the branch `other` into `main` (which was our currently checked-out branch). What would happen if we merged the other way (`main` into `other`)? It might help to think about it in terms of how the above diagram would change.

If you decide to use branches in this course (we encourage it!), **make sure that your final submission occurs on the default `main` branch**, because this is the only one we will mark.

#### Receiving changes from external sources

So far, we've looked at how to upload changes from our computer's local clone of a repository to the GitLab servers. But what happens if someone else makes changes to their local clone, and pushes them? How can we get access to those changes?

Create a second local clone of the repository, in a different folder, to simulate two different users modifying the same repository. (Look at the instructions above if you've forgotten how to do this.) We'll call the two local clones A and B.

Make a change to `test.txt` in clone A, and commit and push it as normal. Now check clone B in IntelliJ. Does it have the changes made in clone A? Hopefully not. Make a different change to `test.txt` in clone B, and commit it. You can also try to push it, but you should run into the error message

> Push Rejected! ... Remote changes need to be merged before pushing.

To understand why this push is rejected, consider the situation:

![Status diagram](img/git-pull1.png)

Part of the push operation is asking the root to move the main branch to point to the most recent commit. But that isn't possible in this case: moving it to `clone B` requires undoing the work from `clone A`, which Git refuses to do. Instead, we can merge the commits together, to reach the following situation:

![Status diagram](img/git-pull2.png)

After having completed the merge, remember to push the commit we were originally trying to push, and the merge commit.

Well, that's one way to access the changes made by clone A on clone B. But having to make a merge each time can be quite tiresome, and what about if one clone wants to access the state of the repository on the other clone without making a commit? We can use something called the **pull** operation.

Reopen `clone A` in IntelliJ, and choose *Git > Pull*. Set the options to `git pull origin main`, and press *Pull*. This simply loads the current state of the remote repository, by downloading commits and moving the branch markers as necessary. In our case, it unifies the knowledge of the repository between the current clone and the remote origin clone:

![Status diagram](img/git-pull3.png)

> *Why is the pull operation called 'pull'?*
> This is something else you should think about on your own, but here's a hint: in what way is it the opposite of the 'push' operation?

Performing a pull each session when you start working on a multi-user project is a good habit to get into, because it allows you to minimise the number of times it is necessary to perform a messy merge operation.

#### Conclusion

We've covered a lot here - repositories, `fork`, `clone`, `add`, `commit`, `push`, `branch`, `checkout`, `merge`, and `pull`! You're not expected to immediately become a Git master, but practising the skills covered here by using the various operations will cause you to improve over time.

A basic understanding of commits and pushes is necessary for this course, since you will be using them to submit much of your work. The other knowledge can be useful in both solo and group projects, but is less important.

In summary:

- `fork` and `clone` at the start of each lab
- `add`, `commit`, and `push` whenever you make changes
- use `checkout` and `branch` to start new branches, then `merge` once you're done
- `pull` whenever you need to get changes from an external source

And most importantly: check your work is accessible from the GitLab UI, on the correct branch, before the submission deadline!

[← Previous Task](task2-design-briefing.md) | [Next Task →](task4-course-information.md)