package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class Contents extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Contents> CREATOR = new zzc();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ParcelFileDescriptor f5129f;
    final int g;
    private final int h;
    private final DriveId i;
    private final boolean j;
    private final String k;

    public Contents(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, DriveId driveId, boolean z, String str) {
        this.f5129f = parcelFileDescriptor;
        this.g = i;
        this.h = i2;
        this.i = driveId;
        this.j = z;
        this.k = str;
    }

    public final InputStream W1() {
        return new FileInputStream(this.f5129f.getFileDescriptor());
    }

    public final int X1() {
        return this.h;
    }

    public final OutputStream Y1() {
        return new FileOutputStream(this.f5129f.getFileDescriptor());
    }

    public ParcelFileDescriptor Z1() {
        return this.f5129f;
    }

    public final int a2() {
        return this.g;
    }

    public final DriveId d() {
        return this.i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f5129f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 5, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 7, this.j);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
