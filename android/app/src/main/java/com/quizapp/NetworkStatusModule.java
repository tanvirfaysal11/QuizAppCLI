package com.quizapp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.Promise;

public class NetworkStatusModule extends ReactContextBaseJavaModule {

    private ReactApplicationContext reactContext;

    public NetworkStatusModule(ReactApplicationContext context) {
        super(context);
        this.reactContext = context;
    }

    @Override
    public String getName() {
        return "NetworkStatus";
    }

    @ReactMethod
    public void isConnected(Promise promise) {
        try {
            ConnectivityManager cm = (ConnectivityManager) reactContext.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            boolean isConnected = activeNetwork != null && activeNetwork.isConnectedOrConnecting();
            promise.resolve(isConnected);
        } catch (Exception e) {
            promise.reject("ERROR", e);
        }
    }
}
