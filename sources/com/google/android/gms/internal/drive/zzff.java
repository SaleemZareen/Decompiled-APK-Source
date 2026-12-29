package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.zza;
import com.google.android.gms.drive.zzu;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzff extends zzu {
    public static final Parcelable.Creator<zzff> CREATOR = new z0();
    private final DataHolder g;
    private final List<DriveId> h;
    private final zza i;
    private final boolean j;

    public zzff(DataHolder dataHolder, List<DriveId> list, zza zzaVar, boolean z) {
        this.g = dataHolder;
        this.h = list;
        this.i = zzaVar;
        this.j = z;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void W1(Parcel parcel, int i) {
        int i2 = i | 1;
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i2, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.i, i2, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
