package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class s3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f6437b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f6436a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f6438c = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f6439d = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f6440e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f6441f = false;
    final boolean g = false;
    final boolean h = false;
    final z3<Context, Boolean> i = null;

    public s3(Uri uri) {
        this.f6437b = uri;
    }

    public final u3<Long> a(String str, long j) {
        return new o3(this, str, Long.valueOf(j), true);
    }

    public final u3<Boolean> b(String str, boolean z) {
        return new p3(this, str, Boolean.valueOf(z), true);
    }

    public final u3<Double> c(String str, double d2) {
        return new q3(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final u3<String> d(String str, String str2) {
        return new r3(this, str, str2, true);
    }
}
