package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new q0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f5087f;
    final IBinder g;
    private final ConnectionResult h;
    private final boolean i;
    private final boolean j;

    zav(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.f5087f = i;
        this.g = iBinder;
        this.h = connectionResult;
        this.i = z;
        this.j = z2;
    }

    public final ConnectionResult W1() {
        return this.h;
    }

    public final i X1() {
        IBinder iBinder = this.g;
        if (iBinder == null) {
            return null;
        }
        return i.a.y2(iBinder);
    }

    public final boolean Y1() {
        return this.i;
    }

    public final boolean Z1() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.h.equals(zavVar.h) && n.b(X1(), zavVar.X1());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f5087f);
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
