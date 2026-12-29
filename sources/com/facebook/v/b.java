package com.facebook.v;

import android.preference.PreferenceManager;
import android.util.Log;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: AnalyticsUserIDStore.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4040a = "b";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f4042c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ReentrantReadWriteLock f4041b = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f4043d = false;

    /* JADX INFO: compiled from: AnalyticsUserIDStore.java */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.c();
        }
    }

    public static String b() {
        if (!f4043d) {
            Log.w(f4040a, "initStore should have been called before calling setUserID");
            c();
        }
        f4041b.readLock().lock();
        try {
            return f4042c;
        } finally {
            f4041b.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        if (f4043d) {
            return;
        }
        f4041b.writeLock().lock();
        try {
            if (f4043d) {
                return;
            }
            f4042c = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
            f4043d = true;
        } finally {
            f4041b.writeLock().unlock();
        }
    }

    public static void d() {
        if (f4043d) {
            return;
        }
        m.b().execute(new a());
    }
}
