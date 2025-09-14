### Task 2 - User Interface

In Android studio, in the file viewer on the left, right-click on the outermost `app` folder, and choose **New** > **Activity** > **Empty Views Activity**. Set the activity name to `PostViewerActivity`, which should automatically set the layout name to `activity_post_viewer`. Check **Launcher Activity** (this makes it so that this activity will automatically open when the app is opened from the Android home screen), leave package name as its default value, set the source language to **Java**, and the target source set to **main**, then choose **Finish**.

#### Understanding the UI editor

Open the editor for this activity by opening the file `app/res/layout/activity_post_viewer.xml`.

![Annotated UI layout diagram](img/ui-layout.png)

Note the following five sections of the UI editor which are especially important:
- **A (View mode).** In Android, UIs are really just an XML file where each node represents an element of the UI. Go to code mode (left button) to check this out. However, we recommend that you build your UIs in design mode (right button), because it's easier to understand what's going on.
- **B (Preview pane).** This shows a live preview of what your UI will look like on an Android device. Drag the diagonal lines icon (highlighted in the above diagram) to preview your UI on a device of a different size, or in horizontal mode. It's important to design UI that adapts to different screen types to ensure compatability and a consistent user experience.
- **C (Palette).** The palette contains the different types of element available for use in your UIs. Add a TextView by dragging and dropping the TextView option in the palette onto the preview pane.
- **D (Component tree).** The component tree contains the different elements currently used in your UI, which are stored in a tree-based data structure. It should currently contain a parent node, likely titled `main`, and now your added TextView, probably named `textView`.
- **E (Attributes pane).** Make sure you have the text view selected by clicking on it in the palette. You can then alter the various properties of this element through the settings exposed in the attributes pane.

We'll highlight a few important attributes available:
- the id determines how your element can be accessed from Java code. For a element with id `textView`, there is a java field `R.id.textView` which stores a unique integer specific to that element, which can then be used to fetch the exact element.
- the text controls what will actually be displayed on screen. Change it and check that your change is reflected in the preview pane.
- the layout width and height alter the size of your element. Set the layout width to `wrap_content` so that the element is properly sized to display all the text you put in, with no wasted space.
- the constraint widget allow you to control how your element is positioned with respect to other elements and the edge of the screen. In the preview pane, drag the hollow circle to the left of the text view onto the left side of the screen, and the right circle to the right of the screen. This will introduce two horizontal constraints, which in combination will center the element horizontally, no matter the size of the user's screen.

Take some time to read through the other options available in the attributes pane, and the other components available in the palette, since you'll need some of them in the upcoming task.

One element that you should definitely be aware of is the recycler view, which allows us to display an arbitrary number of sub-elements of a given type, which is important to use to display each of the responses made to a post in our application. Note that recycler views contain an attribute called `listitem`, which allows you to change the contents of a recycler view from the default text view to a different element (or even a fragment...).

#### Testing your application

Before we can test the application, we may need to increase the Java version used for the application so that it supports some of the more recent Java features used, such as `record` classes. Use the **File** > **Project Structure** > **Modules** menu and set both the source and target compatabilities to at least Java 17. If you don't have any such option avaiable, please talk to your tutors.

Let's actually run the app and ensure it works as expected. Use the play button on the top toolbar to run your app, selecting the virtual device you created (if you haven't done this, refer back to those instructions in week 2, task 1). Wait for the emulator to launch. Your app may launch automatically, or you may be put on the home screen and need to select the icon for your app (which should be a default green Android icon). Wait for your app to launch and ensure it acts as expected. Also, press the button above the emulator which changes your device to landscape mode, and ensure the text view is properly displayed.

The Android studio emulator is notoriously prone to technical issues. If you encounter an issue and can't resolve it, feel free to ask your tutor for assistance. One common issue is that your computer may not have sufficient free space to run the emulator (a couple of gigabytes is typically necessary).

If you have a physical Android phone, you are able to export your application onto your device instead of using the emulator. Please follow the instructions [on the official Android website](https://developer.android.com/codelabs/basic-android-kotlin-compose-connect-device#0) to do so. It's really cool to see your application in action, so we encourage you to do this if possible, but it's completely optional.

#### Fragments

Fragments are essentially smaller UI components that can be embedded within a larger component.

Like how we created an activity, choose **File** > **New** > **Fragment** > **Fragment (Blank)**. Set the name to `MessageFragment`, and the layout name should be set to `fragment_message`. Ensure the source language is Java, and choose **Finish**. You can open up our newly-created fragment just as we did for the activity and edit its appearance in exactly the same manner.

By default, fragments use a frame layout as their base (look at the component tree). You can convert this to a constraint layout by right-clicking on the frame layout, and choosing **Convert FrameLayout to ConstraintLayout**, which allows you to use the constraint widget to position elements easier.

#### Your task

Above, we've explainied the basic steps involved in creating user interfaces in Android. Your task is to now create a UI for viewing all of the messages made for a particular post.

You should begin by editing the `fragment_message` to display the necessary parts of an individual message - the author, the timestamp, and the content. Then, edit `activity_post_viewer` to display the necessary parts of a post and its replies - the post title and author, as well as a recycler view for its replies, and a button to go back to an earlier menu. You may optionally include a scroll layout so that the post title and author remain on screen as the user scrolls vertically through the replies.

- You have some agency in deciding the visual appearance of the UI, provided it contains all the elements shown in the screenshot below.

- Ensure that each element used has a non-empty and distinct ID to facilitate accessing them in the next task.

- Your UI must also adapt appropriately to differently-sized phones by using reasonable constraints.

- Feel free to make the UI look however you want. This is an opportunity to let your creativity shine. The example given uses a scroll view so that the user can scroll through messages while the post title will remain on screen, but you can make it however you wish!

Here's an example UI that would satisfy the task requirements:

![Example UI](img/ui-post-viewer-example.png)

Once you've built the UI, take a screenshot of your UI in the editor and save it as `<your clone>/screenshots/task2.png`. Commit and push your work so the CI can check that this file is present. Note that these files will be manually marked to ensure you have actually completed the task after the deadline, so the CI for this lab can only give an indicative mark.

[← Previous Task](task1-project-setup.md) | [Next Task →](task3-functionality.md)