package com.google.firebase.installations.r;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f9249a;

    private b() {
    }

    public static b b() {
        if (f9249a == null) {
            f9249a = new b();
        }
        return f9249a;
    }

    @Override // com.google.firebase.installations.r.a
    public long a() {
        return System.currentTimeMillis();
    }
}
