package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new uc();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6528f;
    public final long g;
    public final boolean h;
    public final String i;
    public final String j;
    public final String k;
    public final Bundle l;
    public final String m;

    public zzy(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f6528f = j;
        this.g = j2;
        this.h = z;
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = bundle;
        this.m = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 1, this.f6528f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 7, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.m, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
