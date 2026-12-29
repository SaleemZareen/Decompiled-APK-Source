package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: VolleyLog.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3060a = "Volley";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3061b = Log.isLoggable("Volley", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3062c = n.class.getName();

    /* JADX INFO: compiled from: VolleyLog.java */
    static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final boolean f3063c = n.f3061b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0112a> f3064a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3065b = false;

        /* JADX INFO: renamed from: com.android.volley.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VolleyLog.java */
        private static class C0112a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f3066a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f3067b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f3068c;

            public C0112a(String str, long j, long j2) {
                this.f3066a = str;
                this.f3067b = j;
                this.f3068c = j2;
            }
        }

        a() {
        }

        private long c() {
            if (this.f3064a.size() == 0) {
                return 0L;
            }
            long j = this.f3064a.get(0).f3068c;
            List<C0112a> list = this.f3064a;
            return list.get(list.size() - 1).f3068c - j;
        }

        public synchronized void a(String str, long j) {
            if (this.f3065b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f3064a.add(new C0112a(str, j, SystemClock.elapsedRealtime()));
        }

        public synchronized void b(String str) {
            this.f3065b = true;
            long jC = c();
            if (jC <= 0) {
                return;
            }
            long j = this.f3064a.get(0).f3068c;
            n.b("(%-4d ms) %s", Long.valueOf(jC), str);
            for (C0112a c0112a : this.f3064a) {
                long j2 = c0112a.f3068c;
                n.b("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(c0112a.f3067b), c0112a.f3066a);
                j = j2;
            }
        }

        protected void finalize() throws Throwable {
            if (this.f3065b) {
                return;
            }
            b("Request on the loose");
            n.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    private static String a(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i = 2; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClassName().equals(f3062c)) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
            }
        }
        str2 = "<unknown>";
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static void b(String str, Object... objArr) {
        Log.d(f3060a, a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f3060a, a(str, objArr));
    }

    public static void d(Throwable th, String str, Object... objArr) {
        Log.e(f3060a, a(str, objArr), th);
    }

    public static void e(String str, Object... objArr) {
        if (f3061b) {
            Log.v(f3060a, a(str, objArr));
        }
    }

    public static void f(String str, Object... objArr) {
        Log.wtf(f3060a, a(str, objArr));
    }
}
