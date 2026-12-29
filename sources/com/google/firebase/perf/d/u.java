package com.google.firebase.perf.d;

import android.content.Context;
import android.content.SharedPreferences;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: DeviceCacheManager.java */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9370b = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static u f9371c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f9372a;

    private u() {
    }

    private Context b() {
        try {
            com.google.firebase.c.j();
            return com.google.firebase.c.j().i();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static synchronized u d() {
        if (f9371c == null) {
            f9371c = new u();
        }
        return f9371c;
    }

    public com.google.firebase.perf.util.e<Boolean> a(String str) {
        if (str == null) {
            f9370b.a("Key is null when getting boolean value on device cache.");
            return com.google.firebase.perf.util.e.a();
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return com.google.firebase.perf.util.e.a();
            }
        }
        if (!this.f9372a.contains(str)) {
            return com.google.firebase.perf.util.e.a();
        }
        try {
            return com.google.firebase.perf.util.e.e(Boolean.valueOf(this.f9372a.getBoolean(str, false)));
        } catch (ClassCastException e2) {
            f9370b.b("Key %s from sharedPreferences has type other than long: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.e.a();
        }
    }

    public com.google.firebase.perf.util.e<Float> c(String str) {
        if (str == null) {
            f9370b.a("Key is null when getting float value on device cache.");
            return com.google.firebase.perf.util.e.a();
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return com.google.firebase.perf.util.e.a();
            }
        }
        if (!this.f9372a.contains(str)) {
            return com.google.firebase.perf.util.e.a();
        }
        try {
            return com.google.firebase.perf.util.e.e(Float.valueOf(this.f9372a.getFloat(str, 0.0f)));
        } catch (ClassCastException e2) {
            f9370b.b("Key %s from sharedPreferences has type other than float: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.e.a();
        }
    }

    public com.google.firebase.perf.util.e<Long> e(String str) {
        if (str == null) {
            f9370b.a("Key is null when getting long value on device cache.");
            return com.google.firebase.perf.util.e.a();
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return com.google.firebase.perf.util.e.a();
            }
        }
        if (!this.f9372a.contains(str)) {
            return com.google.firebase.perf.util.e.a();
        }
        try {
            return com.google.firebase.perf.util.e.e(Long.valueOf(this.f9372a.getLong(str, 0L)));
        } catch (ClassCastException e2) {
            f9370b.b("Key %s from sharedPreferences has type other than long: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.e.a();
        }
    }

    public com.google.firebase.perf.util.e<String> f(String str) {
        if (str == null) {
            f9370b.a("Key is null when getting String value on device cache.");
            return com.google.firebase.perf.util.e.a();
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return com.google.firebase.perf.util.e.a();
            }
        }
        if (!this.f9372a.contains(str)) {
            return com.google.firebase.perf.util.e.a();
        }
        try {
            return com.google.firebase.perf.util.e.e(this.f9372a.getString(str, BuildConfig.FLAVOR));
        } catch (ClassCastException e2) {
            f9370b.b("Key %s from sharedPreferences has type other than String: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.e.a();
        }
    }

    public synchronized void g(Context context) {
        if (this.f9372a == null && context != null) {
            this.f9372a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
        }
    }

    public boolean h(String str, float f2) {
        if (str == null) {
            f9370b.a("Key is null when setting float value on device cache.");
            return false;
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return false;
            }
        }
        this.f9372a.edit().putFloat(str, f2).apply();
        return true;
    }

    public boolean i(String str, long j) {
        if (str == null) {
            f9370b.a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return false;
            }
        }
        this.f9372a.edit().putLong(str, j).apply();
        return true;
    }

    public boolean j(String str, String str2) {
        if (str == null) {
            f9370b.a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.f9372a.edit().remove(str).apply();
            return true;
        }
        this.f9372a.edit().putString(str, str2).apply();
        return true;
    }

    public boolean k(String str, boolean z) {
        if (str == null) {
            f9370b.a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.f9372a == null) {
            g(b());
            if (this.f9372a == null) {
                return false;
            }
        }
        this.f9372a.edit().putBoolean(str, z).apply();
        return true;
    }
}
