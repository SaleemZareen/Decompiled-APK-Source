package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class zzy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new h7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DriveId f5738f;
    private final MetadataBundle g;

    public zzy(DriveId driveId, MetadataBundle metadataBundle) {
        com.google.android.gms.common.internal.p.k(driveId);
        this.f5738f = driveId;
        com.google.android.gms.common.internal.p.k(metadataBundle);
        this.g = metadataBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f5738f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
