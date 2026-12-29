package com.facebook.internal;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap<String, String> f3846e = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.facebook.n f3847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f3849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3850d = 3;

    public r(com.facebook.n nVar, String str) {
        y.j(str, "tag");
        this.f3847a = nVar;
        this.f3848b = "FacebookSDK." + str;
        this.f3849c = new StringBuilder();
    }

    public static void e(com.facebook.n nVar, int i, String str, String str2) {
        if (com.facebook.h.w(nVar)) {
            String strL = l(str2);
            if (!str.startsWith("FacebookSDK.")) {
                str = "FacebookSDK." + str;
            }
            Log.println(i, str, strL);
            if (nVar == com.facebook.n.DEVELOPER_ERRORS) {
                new Exception().printStackTrace();
            }
        }
    }

    public static void f(com.facebook.n nVar, int i, String str, String str2, Object... objArr) {
        if (com.facebook.h.w(nVar)) {
            e(nVar, i, str, String.format(str2, objArr));
        }
    }

    public static void g(com.facebook.n nVar, String str, String str2) {
        e(nVar, 3, str, str2);
    }

    public static void h(com.facebook.n nVar, String str, String str2, Object... objArr) {
        if (com.facebook.h.w(nVar)) {
            e(nVar, 3, str, String.format(str2, objArr));
        }
    }

    public static synchronized void j(String str) {
        if (!com.facebook.h.w(com.facebook.n.INCLUDE_ACCESS_TOKENS)) {
            k(str, "ACCESS_TOKEN_REMOVED");
        }
    }

    public static synchronized void k(String str, String str2) {
        f3846e.put(str, str2);
    }

    private static synchronized String l(String str) {
        for (Map.Entry<String, String> entry : f3846e.entrySet()) {
            str = str.replace(entry.getKey(), entry.getValue());
        }
        return str;
    }

    private boolean m() {
        return com.facebook.h.w(this.f3847a);
    }

    public void a(String str) {
        if (m()) {
            this.f3849c.append(str);
        }
    }

    public void b(String str, Object... objArr) {
        if (m()) {
            this.f3849c.append(String.format(str, objArr));
        }
    }

    public void c(String str, Object obj) {
        b("  %s:\t%s\n", str, obj);
    }

    public void d() {
        i(this.f3849c.toString());
        this.f3849c = new StringBuilder();
    }

    public void i(String str) {
        e(this.f3847a, this.f3850d, this.f3848b, str);
    }
}
