
## Task 1 - Installations

If you are on lab machines, the Java Development Kit and Android Studio should already be downloaded, but JUnit4 and the Android Virtual Device will not, so you'll still need to complete half of this task.

Since the downloads and installations can take a long time, while you're waiting, you might want to look ahead at the next tasks.

#### The Java Development Kit

Developing Java programs requires the Java Development Kit (JDK), which includes a compiler, analysis tools, a runtime environment, and more.

| Operating system | Instructions |
| --- | --- |
| Windows | Download **version 17** of the JDK from [the Oracle website](https://www.oracle.com/java/technologies/downloads/). Download and launch the executable file, and follow the wizard's instructions. |
| MacOS | Download **version 17** of the JDK from [the Oracle website](https://www.oracle.com/java/technologies/downloads/). Download and launch the macOS installer (`.dmg` file). Launch the `.pkg` file inside, following the instructions. |
| Linux | Use your package manager to install JDK 17. For example, in Ubuntu, run `apt install openjdk-17-jdk` and `apt install openjdk-17-jre`. You may need to update your package list first with `apt update`. |

#### Interactive Development Environments

Completing labs and assessments in this course will require an interactive development environment (IDE) on your computer.

While a number of IDEs exist, the only one we officially support in this course is IntelliJ IDEA. Download the Community Edition from [their website](https://www.jetbrains.com/idea/) and follow the installation instructions. Make sure you get the free Community Edition, not the paid Ultimate Edition!

> *Can I use a different IDE?*
>
> You may use a different IDE if it has the necessary features, but we are not able to provide technical assistance if you run into issues. Furthermore, you will be expected to use IntelliJ IDEA during the final exam, so it is a good idea to understand how it works beforehand.
>
> If you already have an older version of IntelliJ, you can continue to use that, but be aware that the UI may be different when you get to the exam, so don't be caught off-guard.

#### JUnit4

In this course, we use JUnit4 as a framework to run unit tests. We provide this as a shared library and can be downloaded from the [course repository](https://gitlab.cecs.anu.edu.au/comp2100/student-resources/comp2100-shared-libraries). If you already have JUnit, please ensure you are using JUnit4 because other versions are incompatible.

We'll use JUnit4 every week in this course, but for the time being just make sure you have the two `.jar` files (`junit-4.13.jar` and `hamcrest-core-1.3.jar`) saved in your COMP2100 folder.

#### Android Studio

Download the most recent version of [Android Studio](https://developer.android.com/studio/), ensuring you have the 
right version for your OS. If your OS version is not visible under **Download Android Studio**, click on **Download 
Options**.

| Operating system | Instructions |
| --- | --- |
| Windows | Run the executable file and follow the instructions. |
| MacOS | Download the `.dmg` package and drag the app to your `/Applications` directory. |
| Linux | Download the `.zip`, and extract the files to the desired location. To launch Android Studio, launch `studio.sh` from the `bin` directory in the terminal. |

The first time you launch Android Studio, you will be asked to select the appearance and behaviour and download the 
essential packages for Android development.  It usually only appears the first time you launch Android studio. If 
you missed it, you can change the settings later by using the **Settings** or
**Preferences** (depending on OS) option in the File menu.

#### Android Studio Virtual Devices

Keep Android Studio open, because we need to set up one more thing here.  From the main Project Select menu, access the kebab menu (`⁝`) in the top right, and select Virtual Device manager.

Android Virtual Devices are essentially emulators for Android phones that we can use to test and interact with the Android apps we develop later in the course without needing to upload the full `.apk` onto a real phone (which wouldn't even work if you don't use an Android phone).

From the Device Manager, click the plus (`+`) to create a new device. You may wish to test your apps with a variety of emulators, but we'll create one from the preset Medium Phone. Next, choose the system image to be Tiramisu (because it uses API level 33). You will likely need to download this image, which can be done from this menu.

If you experience technical issues with your emulator you may need to configure the Advanced Settings on the next page, but we'll leave them as default for now. Therefore, click Finish and the newly-created Virtual Device should be visible in the Device Manager pane.

Now click its corresponding play button (`▷`) and allow the emulator to open. If you can interact with the emulator (it might be a bit slow) then you're all set up!

[Next Task →](task2-design-briefing.md)