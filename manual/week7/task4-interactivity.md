### Task 4 - Interactivity

#### Tips for interactivity

While our project is able to display content well, the user isn't really able to interact with it beyond scrolling through the available messages. This task will be more open-ended than the previous ones, so we'll give you just a few tips to get you started. Feel free to research online if you need more information or guidance.

If you have captured a `Button` component in the field `button`, you can write code that will run each time the button is pressed:
```java
button.setOnClickListener(v -> {
	// Do something here
});
```
Furthermore, if you look back at the code provided for a custom adapter in the previous task, it allows you to set a click listener that also identifies the index (and Message) that the user tapped. This allows you to make behaviour that differs based on which element in a list is selected.

To go from one activity to another, `Intent`s must be used (refer to the Android lecture for more information about `Intent`s). As a reminder, they can be created and run the following way
```java
Intent intent = new Intent(getApplicationContext(),ActivityOther.class);
intent.putExtra("choice", "hello world");
startActivity(intent);
```
This code creates an intent to move to the `ActivityOther` class. The second line sets a parameter with key `choice` and value `hello world` that can be accessed from `ActivityOther`, allowing you to communicate between activities. You can set as many extra parameters as you need. Finally, we actually execute the intent using the `startActivity` function.

In the new activity, code like
```java
Intent intent = getIntent();
String choice = intent.getStringExtra("choice");
```
fetches the intent used to arrive here, and then stores the parameter in a local variable. For the above example, this is equivalent to setting `choice = "hello world";`.

#### Your task

This task is quite open-ended, and involve the skills practised throughout this lab. If you get stuck, talk to your peers or tutors for guidance.

Implement looking at different posts by following this procedure:

1. When the user taps the back button on the `PostViewerActivity`, they are taken to the `MainActivity`. `MainActivity` should have been created when you made the project. If it hasn't, just create a new empty views activity for it, like we did in task 2.

2. Modify the `MainActivity` UI layout so that it is able to display a list of posts. The appearance is up to you.

3. Make the `MainActivity` display the list of posts taken from the `PostDAO` instance dynamically, like we did in the last task. You might want to define another custom adapter, or there might be a suitable built-in class.

4. When the user taps on a post in the `MainActivity`, launch the `PostViewerActivity`. The `PostViewerActivity` should then display the content of and replies to the post selected by the user.

5. You'll probably need to fix this bug: make the app generate content only when it is first launched, not each time the `PostViewerActivity` is launched.

Once you have completed this task, take a screenshot of the `MainActivity` in your emulator and save it as `<your clone>/screenshots/task4.png`. You should now have three different screenshots saved in that folder (in addition to the readme).

Congratulations! That's the end of this week's miniproject. We understand it's quite a long lab, and Android is such a large topic we've only scratched the surface.

[← Previous Task](task3-functionality.md)