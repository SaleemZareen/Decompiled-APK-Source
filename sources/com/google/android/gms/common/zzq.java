package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new c0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5127f;
    private final String g;
    private final int h;
    private final int i;

    zzq(boolean z, String str, int i, int i2) {
        this.f5127f = z;
        this.g = str;
        this.h = i0.a(i) - 1;
        this.i = q.a(i2) - 1;
    }

    public final boolean W1() {
        return this.f5127f;
    }

    public final int X1() {
        return q.a(this.i);
    }

    public final int Y1() {
        return i0.a(this.h);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 1, this.f5127f);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public final String zza() {
        return this.g;
    }
}
