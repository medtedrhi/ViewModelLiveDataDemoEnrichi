package com.example.viewmodellivedatademoenrichi; // This line places the example Activity in the same app package.

import android.os.Bundle; // This line imports Bundle, which can store simple values during Activity recreation.
import android.view.View; // This line imports View, which is needed for button click listener callbacks.
import android.widget.Button; // This line imports Button so this example can use buttons from the layout.
import android.widget.TextView; // This line imports TextView so this example can display the counter value.

import androidx.annotation.NonNull; // This line imports NonNull to show that the saved state Bundle should not be null.
import androidx.appcompat.app.AppCompatActivity; // This line imports AppCompatActivity for a normal Android screen.

public class MainActivityWithoutViewModelExample extends AppCompatActivity { // This line creates an optional example Activity that is not used as the launcher.

    private static final String KEY_COUNT = "count"; // This line defines the key used to save and restore the primitive counter value.
    private int count = 0; // This line stores the counter in a normal Activity variable that is lost when the Activity is destroyed during rotation.
    private TextView tvCount; // This line declares the TextView that displays the counter value in this old-style example.
    private Button btnIncrement; // This line declares the increment button for this old-style example.
    private Button btnDecrement; // This line declares the decrement button for this old-style example.
    private Button btnReset; // This line declares the reset button for this old-style example.

    @Override // This line tells Java that this method overrides AppCompatActivity onCreate.
    protected void onCreate(Bundle savedInstanceState) { // This line starts onCreate, which runs again after rotation because Android recreates the Activity.
        super.onCreate(savedInstanceState); // This line lets AppCompatActivity do its normal setup before this example code runs.
        setContentView(R.layout.activity_main); // This line reuses the same layout only to demonstrate the older approach.

        tvCount = findViewById(R.id.tvCount); // This line finds the counter TextView from the layout.
        btnIncrement = findViewById(R.id.btnIncrement); // This line finds the increment button from the layout.
        btnDecrement = findViewById(R.id.btnDecrement); // This line finds the decrement button from the layout.
        btnReset = findViewById(R.id.btnReset); // This line finds the reset button from the layout.

        if (savedInstanceState != null) { // This line checks whether Android gave us saved data from before rotation.
            count = savedInstanceState.getInt(KEY_COUNT, 0); // This line restores the primitive int value that was manually saved before recreation.
        } // This line ends the saved state check.

        updateUI(); // This line manually updates the TextView because there is no LiveData observer in this old approach.

        btnIncrement.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for incrementing the normal variable.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps increment.
                count++; // This line changes the Activity variable directly, which mixes UI code and counter logic.
                updateUI(); // This line manually refreshes the TextView after changing the variable.
            } // This line ends the increment click method.
        }); // This line ends the increment click listener.

        btnDecrement.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for decrementing the normal variable.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps decrement.
                count--; // This line changes the Activity variable directly, so the Activity is doing the logic itself.
                updateUI(); // This line manually refreshes the TextView because normal variables do not notify the UI automatically.
            } // This line ends the decrement click method.
        }); // This line ends the decrement click listener.

        btnReset.setOnClickListener(new View.OnClickListener() { // This line starts the click listener for resetting the normal variable.
            @Override // This line tells Java that this method overrides View.OnClickListener onClick.
            public void onClick(View view) { // This line runs when the user taps reset.
                count = 0; // This line resets the Activity variable directly.
                updateUI(); // This line manually refreshes the TextView after resetting the value.
            } // This line ends the reset click method.
        }); // This line ends the reset click listener.
    } // This line ends onCreate.

    @Override // This line tells Java that this method overrides AppCompatActivity onSaveInstanceState.
    protected void onSaveInstanceState(@NonNull Bundle outState) { // This line starts the method Android calls before destroying the Activity for rotation.
        super.onSaveInstanceState(outState); // This line lets AppCompatActivity save its own state first.
        outState.putInt(KEY_COUNT, count); // This line manually saves the primitive int so it can be restored after rotation.
    } // This line ends onSaveInstanceState.

    private void updateUI() { // This line starts a helper method that manually copies the variable value into the TextView.
        tvCount.setText(String.valueOf(count)); // This line updates the UI by hand because this approach does not use LiveData.
    } // This line ends updateUI, showing why this manual method is more limited than ViewModel plus LiveData.
} // This line ends the optional old-style Activity example.
