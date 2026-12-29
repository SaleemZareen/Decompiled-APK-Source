package com.google.android.gms.internal.clearcut;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new t5();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5564f;
    private final int g;
    public final int h;
    private final String i;
    private final String j;
    private final boolean k;
    public final String l;
    private final boolean m;
    private final int n;

    public zzr(String str, int i, int i2, String str2, String str3, String str4, boolean z, z4 z4Var) {
        com.google.android.gms.common.internal.p.k(str);
        this.f5564f = str;
        this.g = i;
        this.h = i2;
        this.l = str2;
        this.i = str3;
        this.j = str4;
        this.k = !z;
        this.m = z;
        this.n = z4Var.zzc();
    }

    public zzr(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
        this.f5564f = str;
        this.g = i;
        this.h = i2;
        this.i = str2;
        this.j = str3;
        this.k = z;
        this.l = str4;
        this.m = z2;
        this.n = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzr) {
            zzr zzrVar = (zzr) obj;
            if (com.google.android.gms.common.internal.n.b(this.f5564f, zzrVar.f5564f) && this.g == zzrVar.g && this.h == zzrVar.h && com.google.android.gms.common.internal.n.b(this.l, zzrVar.l) && com.google.android.gms.common.internal.n.b(this.i, zzrVar.i) && com.google.android.gms.common.internal.n.b(this.j, zzrVar.j) && this.k == zzrVar.k && this.m == zzrVar.m && this.n == zzrVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.n.c(this.f5564f, Integer.valueOf(this.g), Integer.valueOf(this.h), this.l, this.i, this.j, Boolean.valueOf(this.k), Boolean.valueOf(this.m), Integer.valueOf(this.n));
    }

    public final String toString() {
        return "PlayLoggerContext[package=" + this.f5564f + ",packageVersionCode=" + this.g + ",logSource=" + this.h + ",logSourceName=" + this.l + ",uploadAccount=" + this.i + ",loggingId=" + this.j + ",logAndroidId=" + this.k + ",isAnonymous=" + this.m + ",qosTier=" + this.n + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5564f, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 7, this.k);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 9, this.m);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 10, this.n);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
