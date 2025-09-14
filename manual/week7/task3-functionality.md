### Task 3 - Functionality

#### Modifying components

When we created the activity and fragment in the previous task, the XML files we've been editing were not the only files uatomatically created. There are also Java classes called `PostViewerActivity` and `MessageFragment` in the `main` folder (the same location you pasted your source files into).

Open `PostViewerActivity.java`. The function `onCreate` will be called by Android whenever one of these fragments are initialised. It contains some placeholder code for setting up the outer window, which you should leave as is. You should add your code below this placeholder within the `onCreate` function.

We can control our elements with code such as
```java
TextView titleText = findViewById(R.id.textViewTitle);
titleText.setText("Android studio works!");
```

This code fetches the numeric identifier of the element with id `textViewTitle` (if you used a different ID, change this in your code), and captures (gets) the relevant view, which we can store as a `TextView` variable with an implicit cast. Each component (widget) in Android Studio is its own class, which you'll need to import, and then comes with an appropriate interface for controlling its parameters. Here, we set its text to a placeholder.

After copying this code into your program and making any necessary modifications, run your app in the emulator and verify that the text changes as expected.

Next, write some code so that, when the activity is opened, the app is populated with some randomly-generated fake data. You might remember a class that does this from earlier in the semester, and takes one of the `Post`s created to display. The acitivty must then display the title and author of the `Post` using its components. Don't worry about displaying the `Message`s of the post just yet.

Run the emulator and verify this works as expected too.

#### Controlling RecyclerViews through Adapters

It remains for us to control the behaviour of the RecyclerView at runtime so that the messages of the post are correctly displayed.

To communicate between a RecyclerView and a dataset of elements, we must use an Adapter. The following code, adapted from the Android developers' website, gives an example of how we might start writing an adapter for an array of `Message`s. (Can you remember a more appropriate class that we could replace this array with? If you do, we encourage you to replace it to make the task much simpler.)

Copy this code into a new class named `MessageAdapter` and fill out the TODO, similarly to what we did just before. At this point, it's expected that you are still just capturing and editing TextViews (and possibly other simple components, depending on your UI choices).

```java
public class MessageAdapter extends RecyclerView.Adapter<CustomAdapter.ViewHolder> {

	private Message[] localDataSet;
	public MessageAdapter(ArrayList<Message> dataSet) {
		localDataSet = dataSet;
	}

	public static class ViewHolder extends RecyclerView.ViewHolder {
		private final View view;

		public ViewHolder(View view) {
			super(view);
			this.view = view;
		}

		public void display(Message message) {
			// TODO: Capture the relevant components from the view field, and set their parameters appropriately based on the parameter message
		}
	}

	@Override
	public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
		View view = LayoutInflater.from(viewGroup.getContext())
				.inflate(R.layout.fragment_message, viewGroup, false);
		return new ViewHolder(view);
	}
	
	@Override
	public void onBindViewHolder(ViewHolder viewHolder, final int position) {
		viewHolder.display(localDataSet[position]);

		viewHolder.itemView.setOnClickListener(v -> {
			onClickListener.onClick(position, localDataSet[position]);
		});
	}

	@Override
	public int getItemCount() {
		return localDataSet.length();
	}

	private OnClickListener onClickListener;

	public void setOnClickListener(OnClickListener listener) {
		this.onClickListener = listener;
	}

	public interface OnClickListener {
		void onClick(int i, Message message);
	}
}
```

We also need to modify the post viewer activity to utilise this adapter. Write some code which stores the messages to be shown in a field `Message[] messages`. (If you thought of a better class than an array earlier, store it as that class instead! It might make writing the code here much simpler.)

Also write some code to capture the `RecyclerView` into the field `recycler`.

Then, you can use the following snippet to set up the link between the `recycler` and the `messages` using an adapter:
```java
MessageAdapater adapter = new MessageAdapter(messages);
recycler.setLayoutManager(new LinearLayoutManager(getBaseContext()));
recycler.setAdapter(adapter);
adapter.notifyDataSetChanged();
```

Having done so, you should be able to open the project in the emulator and scroll through the replies to a post, which might look something like the following image. Of course, variations in layout and appearance are encouraged.

![What your project might look like](img/functionality-example.png)

#### Your task

Follow the above instructions and verify your program works as expected. Then, take a screenshot of your application in the emulator (like the above picture) and save it as `<your clone>/screenshots/task3.png`.

[← Previous Task](task2-user-interface.md) | [Next Task →](task3-interactivity.md)