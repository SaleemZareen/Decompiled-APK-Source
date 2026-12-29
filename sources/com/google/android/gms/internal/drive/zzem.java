package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzem> CREATOR = new q0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<com.google.android.gms.drive.zzr> f5711f;
    private final int g;

    public zzem(List<com.google.android.gms.drive.zzr> list, int i) {
        this.f5711f = list;
        this.g = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, this.f5711f, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
