package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.TransferPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class zzgo extends AbstractSafeParcelable implements TransferPreferences {
    public static final Parcelable.Creator<zzgo> CREATOR = new q1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5725f;
    private final int g;
    private final boolean h;

    zzgo(int i, int i2, boolean z) {
        this.f5725f = i;
        this.g = i2;
        this.h = z;
    }

    @Override // com.google.android.gms.drive.TransferPreferences
    public final int G1() {
        return this.g;
    }

    @Override // com.google.android.gms.drive.TransferPreferences
    public final boolean R0() {
        return this.h;
    }

    @Override // com.google.android.gms.drive.TransferPreferences
    public final int k1() {
        return this.f5725f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.f5725f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
