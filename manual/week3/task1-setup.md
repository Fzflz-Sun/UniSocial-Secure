## Task 1 - Setup

If you didn't already do this last week, we need to set up the project within IntelliJ. To do that:
- Open IntelliJ, and select **File > New > Project from Version Control**.
- Paste in the HTTPS link found on the GitLab website, like in Task 3 last week
- Choose an appropriate folder, and select **Clone**.
- Follow the steps in the wizard. You should be able to leave most settings as the default, but make sure the correct SDK level is selected.

Next, we will need to set up the local project. Look at the folders `app/src` and `app/test`. Are they coloured blue and green respectively? If so, all good. If not, we will mark these folders according to their contents:

- Right-click on `src`, and select **Mark Directory As... > Sources Root**.
- Right-click on `test`, and select **Mark Directory As... > Test Sources Root**.

This tells IntelliJ where the base folders are located when it tries to build the project. If it does not expect those folders to be the roots, it may demand different package names. For example, the class `dao.MessageComparator` would become `app.src.dao.MessageComparator`.

Next, we need to import JUnit4 to facilitate running unit tests locally (in addition to through the GitLab CI/CD pipeline).

- Go to the **File > Project Structure** window.
- On the left, under **Project Settings**, select **Project** and ensure the SDK is set properly to the one you downloaded last week.
- Again under **Project Settings**, select **Modules**, and navigate to the **Dependencies** tab.
- Press the `+` button, and select the `.jar` files for both JUnit4 and Hamcrest, as you downloaded last week. You can choose multiple files by shift-clicking.
- Press apply.

### Your task

Your task here is simply to get the codebase compiling.

If you aren't able to see the codebase provided this week within IntelliJ, you have probably forgotten to pull the new commits to your fork of the `miniproject` repository.
> *I don't know how to do this!*
> Go back to last week, and look at the Git introduction again. Understanding how to use Git is very important in this course, and tutors won't provide technical support during hackathons and exam, so you'll need to practice this.

At this point, open up one of the four test case files under the `app/test` folder, and try to run it by selecting the 'two green arrows' button to the left of the class name. We naturally don't expect the test cases to pass, but the code should compile.

If your code compiles, move to the next task.

If your code doesn't compile, or if you can't see the 'two green arrows' button, try this common fix:

- Navigate to **File > Invalidate Caches**. Select all of the checkboxes, and press **Invalidate and Restart**.

If this doesn't fix the issue, talk to your tutor.

[Next Task →](task2-design-patterns.md)