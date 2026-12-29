package com.google.android.gms.internal.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new p5();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6684f;
    public int g;
    public int h;
    public long i;
    public int j;

    public zzs(int i, int i2, int i3, long j, int i4) {
        this.f6684f = i;
        this.g = i2;
        this.h = i3;
        this.i = j;
        this.j = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.f6684f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 5, this.i);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 6, this.j);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
