package com.oplus.wrapper.app;

import android.graphics.Rect;

public class WindowConfiguration {

    private final android.app.WindowConfiguration mWindowConfiguration;

    public WindowConfiguration(android.app.WindowConfiguration windowConfiguration) {
        mWindowConfiguration = windowConfiguration;
    }

    public Rect getAppBounds() {
        // OPlus Camera compares the snapshot region even when app bounds are unset.
        Rect bounds = mWindowConfiguration.getAppBounds();
        return bounds != null ? bounds : mWindowConfiguration.getBounds();
    }

    public Rect getBounds() {
        return mWindowConfiguration.getBounds();
    }
}
