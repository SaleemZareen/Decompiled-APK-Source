package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class zzw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new g7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DriveId f5737f;
    private final MetadataBundle g;
    private final Contents h;
    private final Integer i;
    private final boolean j;
    private final String k;
    private final int l;
    private final int m;

    zzw(DriveId driveId, MetadataBundle metadataBundle, Contents contents, int i, boolean z, String str, int i2, int i3) {
        if (contents != null && i3 != 0) {
            com.google.android.gms.common.internal.p.b(contents.a2() == i3, "inconsistent contents reference");
        }
        if (i == 0 && contents == null && i3 == 0) {
            throw new IllegalArgumentException("Need a valid contents");
        }
        com.google.android.gms.common.internal.p.k(driveId);
        this.f5737f = driveId;
        com.google.android.gms.common.internal.p.k(metadataBundle);
        this.g = metadataBundle;
        this.h = contents;
        this.i = Integer.valueOf(i);
        this.k = str;
        this.l = i2;
        this.j = z;
        this.m = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f5737f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.p(parcel, 5, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 6, this.j);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 8, this.l);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 9, this.m);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public zzw(DriveId driveId, MetadataBundle metadataBundle, int i, int i2, ExecutionOptions executionOptions) {
        this(driveId, metadataBundle, null, i2, executionOptions.d(), executionOptions.c(), executionOptions.e(), i);
    }
}
