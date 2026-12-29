package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.query.internal.FilterHolder;

/* JADX INFO: loaded from: classes.dex */
public final class zzgm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgm> CREATOR = new p1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5724f;
    private final String[] g;
    private final DriveId h;
    private final FilterHolder i;

    public zzgm(String str, String[] strArr, DriveId driveId, FilterHolder filterHolder) {
        this.f5724f = str;
        this.g = strArr;
        this.h = driveId;
        this.i = filterHolder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5724f, false);
        com.google.android.gms.common.internal.safeparcel.a.u(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 5, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
