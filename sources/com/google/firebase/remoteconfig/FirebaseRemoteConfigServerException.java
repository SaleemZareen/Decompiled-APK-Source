package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9508f;

    public FirebaseRemoteConfigServerException(int i, String str) {
        super(str);
        this.f9508f = i;
    }

    public int a() {
        return this.f9508f;
    }

    public FirebaseRemoteConfigServerException(int i, String str, Throwable th) {
        super(str, th);
        this.f9508f = i;
    }
}
