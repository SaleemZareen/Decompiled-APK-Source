package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9198b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f9199c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static n f9200d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.installations.r.a f9201a;

    private n(com.google.firebase.installations.r.a aVar) {
        this.f9201a = aVar;
    }

    public static n c() {
        return d(com.google.firebase.installations.r.b.b());
    }

    public static n d(com.google.firebase.installations.r.a aVar) {
        if (f9200d == null) {
            f9200d = new n(aVar);
        }
        return f9200d;
    }

    static boolean g(String str) {
        return f9199c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f9201a.a();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(com.google.firebase.installations.p.d dVar) {
        return TextUtils.isEmpty(dVar.b()) || dVar.h() + dVar.c() < b() + f9198b;
    }
}
