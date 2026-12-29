package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new zzi();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f5192f;
    private final long g;

    public zzh(long j, long j2) {
        this.f5192f = j;
        this.g = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.f5192f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
