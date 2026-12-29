package com.google.android.gms.common;

import android.util.Log;
import com.google.errorprone.annotations.CheckReturnValue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
class h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0 f4987d = new h0(true, 3, 1, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f4988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f4989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Throwable f4990c;

    private h0(boolean z, int i, int i2, String str, Throwable th) {
        this.f4988a = z;
        this.f4989b = str;
        this.f4990c = th;
    }

    @Deprecated
    static h0 b() {
        return f4987d;
    }

    static h0 c(String str) {
        return new h0(false, 1, 5, str, null);
    }

    static h0 d(String str, Throwable th) {
        return new h0(false, 1, 5, str, th);
    }

    static h0 f(int i) {
        return new h0(true, i, 1, null, null);
    }

    static h0 g(int i, int i2, String str, Throwable th) {
        return new h0(false, i, i2, str, th);
    }

    String a() {
        return this.f4989b;
    }

    final void e() {
        if (this.f4988a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f4990c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.f4990c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
