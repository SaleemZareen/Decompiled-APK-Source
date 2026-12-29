package com.facebook;

/* JADX INFO: compiled from: AccessTokenSource.java */
/* JADX INFO: loaded from: classes.dex */
public enum c {
    NONE(false),
    FACEBOOK_APPLICATION_WEB(true),
    FACEBOOK_APPLICATION_NATIVE(true),
    FACEBOOK_APPLICATION_SERVICE(true),
    WEB_VIEW(true),
    CHROME_CUSTOM_TAB(true),
    TEST_USER(true),
    CLIENT_TOKEN(true),
    DEVICE_AUTH(true);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3722f;

    c(boolean z) {
        this.f3722f = z;
    }

    boolean a() {
        return this.f3722f;
    }
}
