package com.example.singleactivityapplication;

import android.app.Application;

import com.clevertap.android.sdk.ActivityLifecycleCallback;
import com.clevertap.android.sdk.CleverTapAPI;

public class App extends Application {

    @Override
    public void onCreate() {
        // Must be registered BEFORE super.onCreate()
        ActivityLifecycleCallback.register(this);
        super.onCreate();
        CleverTapAPI.setDebugLevel(CleverTapAPI.LogLevel.VERBOSE);
    }
}
