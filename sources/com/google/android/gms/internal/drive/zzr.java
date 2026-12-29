package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new f7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5736f;

    public zzr(int i) {
        com.google.android.gms.common.internal.p.b(i == 536870912 || i == 805306368, "Cannot create a new read-only contents!");
        this.f5736f = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.f5736f);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
