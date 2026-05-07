package com.example.viewmodellivedatademoenrichi; // This line places the class inside the app package so Android can find it.

import androidx.lifecycle.LiveData; // This line imports LiveData, which exposes observable data in a read-only way.
import androidx.lifecycle.MutableLiveData; // This line imports MutableLiveData, which allows the ViewModel to change the data.
import androidx.lifecycle.ViewModel; // This line imports ViewModel, which survives configuration changes like screen rotation.

public class CounterViewModel extends ViewModel { // This line creates a ViewModel class that stores counter logic away from the Activity.

    private final MutableLiveData<Integer> countLiveData; // This line creates editable LiveData that should be changed only inside the ViewModel.

    public CounterViewModel() { // This line starts the constructor that runs when the ViewModel is created for the first time.
        countLiveData = new MutableLiveData<>(0); // This line initializes the counter with zero so observers immediately receive a starting value.
    } // This line ends the constructor.

    public void increment() { // This line starts a method that increases the counter from the main thread.
        Integer currentCount = countLiveData.getValue(); // This line reads the current counter value from MutableLiveData.
        int safeCount = currentCount != null ? currentCount : 0; // This line protects the app by using zero if the current value is missing.
        countLiveData.setValue(safeCount + 1); // This line uses setValue because button clicks run on the main UI thread.
    } // This line ends the increment method.

    public void decrement() { // This line starts a method that decreases the counter from the main thread.
        Integer currentCount = countLiveData.getValue(); // This line reads the current counter value from MutableLiveData.
        int safeCount = currentCount != null ? currentCount : 0; // This line protects the app by using zero if the current value is missing.
        countLiveData.setValue(safeCount - 1); // This line uses setValue because this method is called from the main UI thread.
    } // This line ends the decrement method.

    public void reset() { // This line starts a method that resets the counter from the main thread.
        countLiveData.setValue(0); // This line uses setValue to publish zero immediately on the main UI thread.
    } // This line ends the reset method.

    public void incrementFromBackground() { // This line starts a method that demonstrates updating LiveData from a background thread.
        new Thread(new Runnable() { // This line creates a new background thread so the example does not run on the UI thread.
            @Override // This line tells Java that the next method implements the Runnable run method.
            public void run() { // This line starts the work that runs in the background thread.
                Integer currentCount = countLiveData.getValue(); // This line reads the latest value before posting an updated value.
                int safeCount = currentCount != null ? currentCount : 0; // This line protects the app by using zero if the current value is missing.
                countLiveData.postValue(safeCount + 1); // This line uses postValue because postValue is safe to call from a background thread.
            } // This line ends the background thread work.
        }).start(); // This line starts the background thread so postValue can send the new value back to LiveData.
    } // This line ends the background increment method.

    public LiveData<Integer> getCount() { // This line exposes the counter as read-only LiveData for the Activity.
        return countLiveData; // This line returns LiveData so the Activity can observe changes but cannot directly edit the value.
    } // This line ends the getter method.
} // This line ends the CounterViewModel class.
