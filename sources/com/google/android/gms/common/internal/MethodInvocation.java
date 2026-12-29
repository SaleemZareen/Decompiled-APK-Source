package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new k0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4995f;
    private final int g;
    private final int h;
    private final long i;
    private final long j;
    private final String k;
    private final String l;
    private final int m;
    private final int n;

    public MethodInvocation(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f4995f = i;
        this.g = i2;
        this.h = i3;
        this.i = j;
        this.j = j2;
        this.k = str;
        this.l = str2;
        this.m = i4;
        this.n = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4995f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 8, this.m);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 9, this.n);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
