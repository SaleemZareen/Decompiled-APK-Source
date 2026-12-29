package com.google.android.gms.internal.auth;

import android.net.Uri;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f5270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f5271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f5272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f5273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f5274f;
    final boolean g;
    final boolean h;
    final p0 i;

    public h0(Uri uri) {
        this(null, uri, BuildConfig.FLAVOR, BuildConfig.FLAVOR, false, false, false, false, null);
    }

    private h0(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, p0 p0Var) {
        this.f5269a = null;
        this.f5270b = uri;
        this.f5271c = BuildConfig.FLAVOR;
        this.f5272d = BuildConfig.FLAVOR;
        this.f5273e = z;
        this.f5274f = false;
        this.g = z3;
        this.h = false;
        this.i = null;
    }

    public final h0 a() {
        return new h0(null, this.f5270b, this.f5271c, this.f5272d, this.f5273e, false, true, false, null);
    }

    public final h0 b() {
        if (this.f5271c.isEmpty()) {
            return new h0(null, this.f5270b, this.f5271c, this.f5272d, true, false, this.g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final l0 c(String str, double d2) {
        return new f0(this, str, Double.valueOf(0.0d), true);
    }

    public final l0 d(String str, long j) {
        return new d0(this, str, Long.valueOf(j), true);
    }

    public final l0 e(String str, boolean z) {
        return new e0(this, str, Boolean.valueOf(z), true);
    }

    public final l0 f(String str, Object obj, z4 z4Var) {
        return new g0(this, "getTokenRefactor__blocked_packages", obj, true, z4Var, null);
    }
}
