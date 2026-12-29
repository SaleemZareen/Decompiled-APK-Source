package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f6949d;

    public l3(String str, String str2, Bundle bundle, long j) {
        this.f6946a = str;
        this.f6947b = str2;
        this.f6949d = bundle;
        this.f6948c = j;
    }

    public static l3 a(zzas zzasVar) {
        return new l3(zzasVar.f7189f, zzasVar.h, zzasVar.g.b2(), zzasVar.i);
    }

    public final zzas b() {
        return new zzas(this.f6946a, new zzaq(new Bundle(this.f6949d)), this.f6947b, this.f6948c);
    }

    public final String toString() {
        String str = this.f6947b;
        String str2 = this.f6946a;
        String strValueOf = String.valueOf(this.f6949d);
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(str2).length() + String.valueOf(strValueOf).length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }
}
