package com.google.android.gms.internal.clearcut;

import android.net.Uri;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f5463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5467f;

    public p(Uri uri) {
        this(null, uri, BuildConfig.FLAVOR, BuildConfig.FLAVOR, false, false);
    }

    private p(String str, Uri uri, String str2, String str3, boolean z, boolean z2) {
        this.f5462a = str;
        this.f5463b = uri;
        this.f5464c = str2;
        this.f5465d = str3;
        this.f5466e = z;
        this.f5467f = z2;
    }

    public final <T> f<T> a(String str, T t, o<T> oVar) {
        return f.c(this, str, t, oVar);
    }

    public final f<String> b(String str, String str2) {
        return f.d(this, str, null);
    }

    public final f<Boolean> e(String str, boolean z) {
        return f.e(this, str, false);
    }

    public final p f(String str) {
        boolean z = this.f5466e;
        if (z) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        return new p(this.f5462a, this.f5463b, str, this.f5465d, z, this.f5467f);
    }

    public final p h(String str) {
        return new p(this.f5462a, this.f5463b, this.f5464c, str, this.f5466e, this.f5467f);
    }
}
