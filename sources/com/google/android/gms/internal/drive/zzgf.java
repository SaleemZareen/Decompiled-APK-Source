package com.google.android.gms.internal.drive;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzgf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgf> CREATOR = new l1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ParcelFileDescriptor f5721f;
    private final IBinder g;
    private final String h;

    zzgf(ParcelFileDescriptor parcelFileDescriptor, IBinder iBinder, String str) {
        this.f5721f = parcelFileDescriptor;
        this.g = iBinder;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f5721f, i | 1, false);
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
