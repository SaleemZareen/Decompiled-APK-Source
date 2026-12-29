package com.facebook.login;

/* JADX INFO: compiled from: LoginBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public enum c {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true),
    NATIVE_ONLY(true, true, false, false, false, true),
    KATANA_ONLY(false, true, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false),
    WEB_VIEW_ONLY(false, false, true, false, false, false),
    DIALOG_ONLY(false, true, true, false, true, true),
    DEVICE_AUTH(false, false, false, true, false, false);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3930f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;

    c(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f3930f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
        this.k = z6;
    }

    boolean a() {
        return this.j;
    }

    boolean g() {
        return this.i;
    }

    boolean h() {
        return this.k;
    }

    boolean i() {
        return this.f3930f;
    }

    boolean k() {
        return this.g;
    }

    boolean m() {
        return this.h;
    }
}
