package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f7198f;
    private final ConnectionResult g;
    private final zav h;

    zak(int i, ConnectionResult connectionResult, zav zavVar) {
        this.f7198f = i;
        this.g = connectionResult;
        this.h = zavVar;
    }

    public final ConnectionResult W1() {
        return this.g;
    }

    public final zav X1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f7198f);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
