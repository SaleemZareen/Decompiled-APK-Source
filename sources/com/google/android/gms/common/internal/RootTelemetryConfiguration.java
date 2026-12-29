package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new b1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4996f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final int j;

    public RootTelemetryConfiguration(int i, boolean z, boolean z2, int i2, int i3) {
        this.f4996f = i;
        this.g = z;
        this.h = z2;
        this.i = i2;
        this.j = i3;
    }

    public int W1() {
        return this.i;
    }

    public int X1() {
        return this.j;
    }

    public boolean Y1() {
        return this.g;
    }

    public boolean Z1() {
        return this.h;
    }

    public int a2() {
        return this.f4996f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, a2());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 2, Y1());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, Z1());
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, W1());
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 5, X1());
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
