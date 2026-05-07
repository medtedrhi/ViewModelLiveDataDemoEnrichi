package com.example.viewmodellivedatademoenrichi; // This line places MainActivity inside the app package declared in the manifest.

import android.os.Bundle; // This line imports Bundle, which Android uses to pass saved Activity state.
import android.view.View; // This line imports View, which is needed for button click listener callbacks.
import android.widget.Button; // This line imports Button so the Activity can reference button views.
import android.widget.TextView; // This line imports TextView so the Activity can show the counter value.

import androidx.appcompat.app.AppCompatActivity; // This line imports AppCompatActivity for backward-compatible Activity behavior.
import androidx.lifecycle.Observer; // This line imports Observer so the Activity can react to LiveData changes.
import androidx.lifecycle.ViewModelProvider; // This line imports ViewModelProvider, which gives the Activity its ViewModel.

public class MainActivity extends AppCompatActivity { // This line creates the main screen and makes it a LifecycleOwner through AppCompatActivity.

    private TextView tvCount; // This line declares the TextView that displays the counter value.
    private Button btnIncrement; // This line declares the button that increments the counter.
    private Button btnDecrement; // This line declares the button that decrements the counter.
    private Button btnReset; // This line declares the button that resets the counter.
    private Button btnBackgroundIncrement; // This line declares the button that increments the counter from a background thread.
    private CounterViewModel viewModel; // This line declares the ViewModel that stores the counter data and logic.

    @Override // This line tells Java that this method overrides AppCompatActivity onCreate.
    protected void onCreate(Bundle savedInstanceState) { // This line starts onCreate, which runs whenever Android creates this Activity screen.
        super.onCreate(savedInstanceState); // This line lets AppCompatActivity do its normal setup before our code runs.
        setContentView(R.layout.activity_main); // This line connects this Activity to the XML layout file.

        tvCount = findViewById(R.id.tvCount); // This line finds the counter TextView from the layout.
        btnIncrement = findViewById(R.id.btnIncrement); // This line finds the increment button from the layout.
        btnDecrement = findViewById(R.id.btnDecrement); // This line finds the decrement button from the layout.
        btnReset = findViewById(R.id.btnReset); // This line finds the reset button from the layout.
        btnBackgroundIncrement = findViewById(R.id.btnBackgroundIncrement); // This line finds the background increment button from the layout.

        viewModel = new ViewModelProvider(this).get(CounterViewModel.class); // This line gets the ViewModel, and ViewModelProvider returns the same instance after rotation.

        viewModel.getCount().observe(this, new Observer<Integer>() { // This line observes LiveData using this Activity as the LifecycleOwner.
            @Override // This line tells Java that this method overrides Observer onChanged.
            public void onChanged(Integer count) { // This line runs automatically whenever LiveData publishes a new counter value.
                tvCount.setText(String.valueOf(count)); // This line updates the TextView so the UI always matches the LiveData value.
            } // This line ends the onChanged method.
        }); // This line ends the lifecycle-aware observer, which updates only when the Activity is STARTED or RESUMED and is removed when destroyed.

        btnIncrement.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for the increment button.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps the increment button.
                viewModel.increment(); // This line asks the ViewModel to handle the increment logic while the Activity only handles UI events.
            } // This line ends the increment click method.
        }); // This line ends the increment click listener.

        btnDecrement.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for the decrement button.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps the decrement button.
                viewModel.decrement(); // This line asks the ViewModel to handle the decrement logic while keeping logic out of the Activity.
            } // This line ends the decrement click method.
        }); // This line ends the decrement click listener.

        btnReset.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for the reset button.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps the reset button.
                viewModel.reset(); // This line asks the ViewModel to reset the counter instead of changing data directly in the Activity.
            } // This line ends the reset click method.
        }); // This line ends the reset click listener.

        btnBackgroundIncrement.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for the background increment button.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps the background increment button.
                viewModel.incrementFromBackground(); // This line asks the ViewModel to demonstrate postValue from a background thread.
            } // This line ends the background increment click method.
        }); // This line ends the background increment click listener.
    } // This line ends onCreate.
} // This line ends MainActivity.
