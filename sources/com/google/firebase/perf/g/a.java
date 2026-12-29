package com.google.firebase.perf.g;

import java.util.Locale;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f9390c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9392b;

    public a(b bVar) {
        this.f9392b = false;
        this.f9391a = bVar == null ? b.c() : bVar;
    }

    public static a e() {
        if (f9390c == null) {
            synchronized (a.class) {
                if (f9390c == null) {
                    f9390c = new a();
                }
            }
        }
        return f9390c;
    }

    public void a(String str) {
        if (this.f9392b) {
            this.f9391a.a(str);
        }
    }

    public void b(String str, Object... objArr) {
        if (this.f9392b) {
            this.f9391a.a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void c(String str) {
        if (this.f9392b) {
            this.f9391a.b(str);
        }
    }

    public void d(String str, Object... objArr) {
        if (this.f9392b) {
            this.f9391a.b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void f(String str) {
        if (this.f9392b) {
            this.f9391a.d(str);
        }
    }

    public void g(String str, Object... objArr) {
        if (this.f9392b) {
            this.f9391a.d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void h(boolean z) {
        this.f9392b = z;
    }

    public void i(String str) {
        if (this.f9392b) {
            this.f9391a.e(str);
        }
    }

    public void j(String str, Object... objArr) {
        if (this.f9392b) {
            this.f9391a.e(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    private a() {
        this(null);
    }
}
