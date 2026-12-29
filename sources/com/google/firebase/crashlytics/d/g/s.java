package com.google.firebase.crashlytics.d.g;

/* JADX INFO: compiled from: DeliveryMechanism.java */
/* JADX INFO: loaded from: classes.dex */
public enum s {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8209f;

    s(int i) {
        this.f8209f = i;
    }

    public static s a(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int g() {
        return this.f8209f;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f8209f);
    }
}
