package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new k1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RootTelemetryConfiguration f4993f;
    private final boolean g;
    private final boolean h;
    private final int[] i;
    private final int j;
    private final int[] k;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f4993f = rootTelemetryConfiguration;
        this.g = z;
        this.h = z2;
        this.i = iArr;
        this.j = i;
        this.k = iArr2;
    }

    public int W1() {
        return this.j;
    }

    public int[] X1() {
        return this.i;
    }

    public int[] Y1() {
        return this.k;
    }

    public boolean Z1() {
        return this.g;
    }

    public boolean a2() {
        return this.h;
    }

    public final RootTelemetryConfiguration b2() {
        return this.f4993f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f4993f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 2, Z1());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, a2());
        com.google.android.gms.common.internal.safeparcel.a.o(parcel, 4, X1(), false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 5, W1());
        com.google.android.gms.common.internal.safeparcel.a.o(parcel, 6, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
