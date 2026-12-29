package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.zzu;

/* JADX INFO: loaded from: classes.dex */
public final class zzfv extends zzu {
    public static final Parcelable.Creator<zzfv> CREATOR = new g1();
    final DataHolder g;

    public zzfv(DataHolder dataHolder) {
        this.g = dataHolder;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void W1(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
