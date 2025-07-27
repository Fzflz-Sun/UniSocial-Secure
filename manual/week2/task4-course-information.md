## Task 4 - Course information

> *Help! I can't see the images!*
> If you are viewing this file in your IDE, the images may not render properly. You should view this file instead through the web GitLab interface.

#### Continuous integration

Continuous integration (CI) is a widely-used technique in software development, which is capable of automating testing. The CI for this repo will run each time you make a push with new code. If you need to run it manually, you can do so from the GitLab website by clicking **Run Pipeline** under **Build** > **Pipelines** on the left-hand side.

![How to run pipeline the first time](img/pipeline-how-to-run.png "How to run pipeline the first time")

Note that the pipeline runs separately on each branch. Since this week we're in the `week-2` branch, make sure you are looking at the correct branch on the web view.

On the project page, you will see an icon indicating the status of the pipeline:
- initially, the pipeline is waiting to be picked up by a runner (basically, a server hosted by the college that will execute the CI script)
- it will then transform to ![blue moon symbol](img/pipeline-running.png "blue moon symbol"){height=20px}, indicating your changes are being checked.
- if it becomes a ![red cross symbol](img/pipeline-failed.png "red cross symbol"){height=20px}, there is an issue with your repository. Click on the symbol, then view the logs, to get feedback about why the pipeline has failed:

![example CI Output](img/pipeline-ci.png "example CI Output")

Here, the student has not filled out the Integrity document.

- if it becomes a yellow symbol, there is no issue with your repository, but you have not yet completed the lab.

- if it becomes a green tick ![green tick](img/pipeline-passed.png "green tick symbol"){height=20px} you have completely finished the lab.

> **You cannot get any marks for a red cross.**
>
> **For a yellow symbol, you will get a fraction of the marks for each week proportional to how many test cases you pass.**
>
> **For a green tick, you will get the full marks for that lab.**

This week (week 2, Onboarding) is not worth any marks, although it still contributes to your golden token.

Each subsequent lab is worth one mark.

We will run the test cases ourselves to determine your mark, based on the GitLab fork. This means that, if your test cases pass in your IDE but not in GitLab, you may not receive the corresponding marks.

If you can't work out why your pipeline failed, talk to your tutor.
Please do not edit the `.gitlab-ci.yml` file in your fork. 
We do not guarantee that the CI is punctual (near deadlines, it tends to be heavily used). To ensure the CI gives you feedback and you can resolve any issues, you should finish and push your solution at least 8 hours before the lab is due.

#### Important information

- All labs are submitted by pushing to that week's branch of your fork of this repository.
- No submissions will be accepted after that lab's hard deadline, which is listed on Canvas.
- You are responsible for ensuring that the COMP2100 marker account is able to access your fork. To check, on GitLab go to the **Manage > Members** menu. The COMP2100 account should be there by default, but if it isn't, choose **Invite Members** and search for "COMP2100". Select the marker bot named COMP2100 and give it **Maintainer** permissions.
- Ensure that your submission passes the CI and gets a green tick!

#### Your task

Fill out the integrity document (Integrity.md) if you haven't already, and ensure that you get a green tick on the pipeline.

Congratulations on completing the first lab in COMP2100.

[← Previous Task](task3-git-introduction.md)