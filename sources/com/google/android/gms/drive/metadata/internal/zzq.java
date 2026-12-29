package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new p();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f5170f;
    final long g;
    final int h;

    public zzq(String str, long j, int i) {
        this.f5170f = str;
        this.g = j;
        this.h = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5170f, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
