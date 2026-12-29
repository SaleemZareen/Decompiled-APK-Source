package com.google.firebase.perf.g;

import android.util.Log;

/* JADX INFO: compiled from: LogWrapper.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f9393a;

    private b() {
    }

    public static synchronized b c() {
        if (f9393a == null) {
            f9393a = new b();
        }
        return f9393a;
    }

    void a(String str) {
        Log.d("FirebasePerformance", str);
    }

    void b(String str) {
        Log.e("FirebasePerformance", str);
    }

    void d(String str) {
        Log.i("FirebasePerformance", str);
    }

    void e(String str) {
        Log.w("FirebasePerformance", str);
    }
}
