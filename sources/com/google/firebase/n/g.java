package com.google.firebase.n;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: HeartBeatInfoStorage.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f9331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f9332c = new SimpleDateFormat("dd/MM/yyyy z");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f9333a;

    private g(Context context) {
        this.f9333a = context.getSharedPreferences("FirebaseAppHeartBeat", 0);
        context.getSharedPreferences("FirebaseAppHeartBeatStorage", 0);
    }

    static synchronized g a(Context context) {
        if (f9331b == null) {
            f9331b = new g(context);
        }
        return f9331b;
    }

    static boolean b(long j, long j2) {
        Date date = new Date(j);
        Date date2 = new Date(j2);
        SimpleDateFormat simpleDateFormat = f9332c;
        return !simpleDateFormat.format(date).equals(simpleDateFormat.format(date2));
    }

    synchronized boolean c(long j) {
        return d("fire-global", j);
    }

    synchronized boolean d(String str, long j) {
        if (!this.f9333a.contains(str)) {
            this.f9333a.edit().putLong(str, j).apply();
            return true;
        }
        if (!b(this.f9333a.getLong(str, -1L), j)) {
            return false;
        }
        this.f9333a.edit().putLong(str, j).apply();
        return true;
    }
}
