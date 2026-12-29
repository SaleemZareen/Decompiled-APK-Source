package com.facebook.v;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;

/* JADX INFO: compiled from: AppEventsLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f4061a;

    /* JADX INFO: compiled from: AppEventsLogger.java */
    public enum a {
        AUTO,
        EXPLICIT_ONLY
    }

    private g(Context context, String str, AccessToken accessToken) {
        this.f4061a = new h(context, str, accessToken);
    }

    public static void a(Application application, String str) {
        h.a(application, str);
    }

    public static String c(Context context) {
        return h.e(context);
    }

    public static a d() {
        return h.f();
    }

    public static String e() {
        return b.b();
    }

    public static void f(Context context, String str) {
        h.i(context, str);
    }

    public static g h(Context context) {
        return new g(context, null, null);
    }

    public static void i() {
        h.u();
    }

    public void b() {
        this.f4061a.c();
    }

    public void g(String str, Bundle bundle) {
        this.f4061a.m(str, bundle);
    }
}
