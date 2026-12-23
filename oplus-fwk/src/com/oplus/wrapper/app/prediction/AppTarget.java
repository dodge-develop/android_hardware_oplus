package com.oplus.wrapper.app.prediction;

import android.content.pm.ShortcutInfo;
import android.os.Parcelable;
import android.os.UserHandle;

public class AppTarget {
    private final android.app.prediction.AppTarget mAppTarget;

    public AppTarget() {
        this(null);
    }

    public AppTarget(android.app.prediction.AppTarget appTarget) {
        mAppTarget = appTarget;
    }

    public android.app.prediction.AppTarget getAppTarget() {
        return mAppTarget;
    }

    public ShortcutInfo getShortcutInfo() {
        return mAppTarget != null ? mAppTarget.getShortcutInfo() : null;
    }

    public String getClassName() {
        return mAppTarget != null ? mAppTarget.getClassName() : null;
    }

    public String getPackageName() {
        return mAppTarget != null ? mAppTarget.getPackageName() : null;
    }

    public UserHandle getUser() {
        return mAppTarget != null ? mAppTarget.getUser() : null;
    }

    public Parcelable getParcelable() {
        return mAppTarget;
    }
}
