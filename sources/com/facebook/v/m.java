package com.facebook.v;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: InternalAppEventsLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f4074a;

    public m(Context context) {
        this.f4074a = new h(context, (String) null, (AccessToken) null);
    }

    static Executor b() {
        return h.d();
    }

    public static g.a c() {
        return h.f();
    }

    static String d() {
        return h.h();
    }

    public static void m(Map<String, String> map) {
        p.j(map);
    }

    public void a() {
        this.f4074a.c();
    }

    public void e(String str, double d2, Bundle bundle) {
        if (com.facebook.h.i()) {
            this.f4074a.l(str, d2, bundle);
        }
    }

    public void f(String str, Bundle bundle) {
        if (com.facebook.h.i()) {
            this.f4074a.m(str, bundle);
        }
    }

    public void g(String str, String str2) {
        this.f4074a.o(str, str2);
    }

    public void h(String str) {
        if (com.facebook.h.i()) {
            this.f4074a.p(str, null, null);
        }
    }

    public void i(String str, Bundle bundle) {
        if (com.facebook.h.i()) {
            this.f4074a.p(str, null, bundle);
        }
    }

    public void j(String str, Double d2, Bundle bundle) {
        if (com.facebook.h.i()) {
            this.f4074a.p(str, d2, bundle);
        }
    }

    public void k(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (com.facebook.h.i()) {
            this.f4074a.q(str, bigDecimal, currency, bundle);
        }
    }

    public void l(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (com.facebook.h.i()) {
            this.f4074a.s(bigDecimal, currency, bundle);
        }
    }

    public m(Context context, String str) {
        this.f4074a = new h(context, str, (AccessToken) null);
    }

    public m(String str, String str2, AccessToken accessToken) {
        this.f4074a = new h(str, str2, accessToken);
    }
}
