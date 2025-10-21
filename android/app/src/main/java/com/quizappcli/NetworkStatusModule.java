package com.quizappcli;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.Promise;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.content.Context;

public class NetworkStatusModule extends ReactContextBaseJavaModule {
    private ReactApplicationContext reactContext;

    public NetworkStatusModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.reactContext = reactContext;
    }

    @Override
    public String getName() {
        return "NetworkStatus";
    }

    @ReactMethod
    public void isOnline(Promise promise) {
        ConnectivityManager cm = (ConnectivityManager) reactContext.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isConnectedOrConnecting();
        promise.resolve(isConnected);
    }
}
