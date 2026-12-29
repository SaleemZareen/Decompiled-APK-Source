package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.zzu;

/* JADX INFO: loaded from: classes.dex */
public final class zzft extends zzu {
    public static final Parcelable.Creator<zzft> CREATOR = new f1();
    final DataHolder g;
    final boolean h;

    public zzft(DataHolder dataHolder, boolean z) {
        this.g = dataHolder;
        this.h = z;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void W1(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
