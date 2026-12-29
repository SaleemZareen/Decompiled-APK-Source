package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzfr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfr> CREATOR = new e1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ParcelFileDescriptor f5716f;

    public zzfr(ParcelFileDescriptor parcelFileDescriptor) {
        this.f5716f = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f5716f, i | 1, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
