### Task 1 - Project setup

#### Merging work

We've worked on different parts of the app the different branches `week-3` through `week-6`. This is development-wise a good strategy because it allows us to separate our work and ensure each works individually, and even if our code didn't work (or even compile) on one of the branches, it works on all of the others. However, because we'll be working on the complete frontend, and needing to change our folder structure this week, it's necessary to combine these disparate branches by merging our work together.

Note that, even if you haven't finished or attempted the previous labs, you are still completely able to obtain the mark for this lab, but you won't finish with a completely working project.

If you're able to merge each of the other branches into `week-7`, you may do so yourself however you like. If you can't remember how to merge, follow these instructions:

1. In IntelliJ, use the **Git** > **Branches** menu to select `week-7` and choose **Checkout**. Because this is the branch we are merging into, this is what we must have in our working tree (this is the HEAD pointer we discussed in week 2).
2. Then, select **Git** > **Merge** and put `week-3` in the text box. The window title should say "Merge into `week-7`".
3. Process any merge conflicts that arise by choosing to keep the most recent version of the files, so you get all updates to the source files released throughout the weeks, and it includes all of your work in the previous labs. Of course, if your code for a particular week doesn't compile, you won't be able to include that work.
4. Repeat steps 2 and 3 for the `week-4`, `week-5`, and `week-6` branches.
5. Each of the merge operations performed in step 3 created a commit. Remember to push these commits through IntelliJ, and check the GitLab web view to ensure your merges have been correctly processed.

#### Android Studio setup

In week 2, we installed Android Studio and set up an emulator for it. If you haven't done so, these are essential this week, so you'll need to go back and install them now.

In a file explorer, open the `android` subfolder in your clone. It will contain just one file, `readme.md`. Delete this file. (It was only there because Git won't process empty folders.)

Open Android Studio, and choose **New Project**. Choose the **Empty Views Activity** template and set the following project parameters:
- set the name to "COMP2100 Miniproject"
- leave the package name unchanged
- set the save location to the `android` folder of your git clone (if you don't, the CI won't be able to detect it)
- set the language to Java (if there's no option for this, you probably selected the **Empty Activity** template, not the **Empty Views Activity** template)
Create the project and wait for the gradle import to finish, which may take a few minutes -- read ahead in the meantime. If it takes more than five minutes, talk to your tutors, because something may have gone wrong.

#### Importing source code

We've created an empty project in Android Studio. Now, let's import our backend code. By file explorer or command line, copy the `<your clone>/app/src` folder (containing your source code, as previously merged), and in Android Studio, paste them to an address like
```
<your clone>/android/app/src/main/java/[com/comp2100/comp2100miniproject]
```
Note that the part of the address in square brackets depends on the package name set during project creation, but it should contain a file named something like `MainActivity.java`.

Click through some of the source files to ensure that there are no package issues. By copying the files through Android Studio, some of the package names (for example, at the top of classes and in import statements) will have been changed. This is fine for this week, because the CI won't build your project. If there are any remaining issues, please rectify those yourself by adding the necessary additional packages.

#### Your task

**[Edited 18/09]** Open the file `build.gradle` at the root of the project and set each of `compileSdk`, `minSdk`, and `targetSdk` to 34 (by changing the number after the space). This allows us to use Java 17 functions, such as `String.formatted`.

Once you've successfully created your Android studio project and copied all of the source code into it without syntax errors, you've finished this task.

If you run into any issues, feel free to consult other students in your lab, talk to your tutors, or ask on the Ed forum.

[Next Task →](task2-user-interface.md)