package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f6274f;
    final zzj g;
    final com.google.android.gms.location.n h;
    final e i;

    zzl(int i, zzj zzjVar, IBinder iBinder, IBinder iBinder2) {
        this.f6274f = i;
        this.g = zzjVar;
        e cVar = null;
        this.h = iBinder == null ? null : com.google.android.gms.location.m.y2(iBinder);
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new c(iBinder2);
        }
        this.i = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f6274f);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.location.n nVar = this.h;
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 3, nVar == null ? null : nVar.asBinder(), false);
        e eVar = this.i;
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 4, eVar != null ? eVar.asBinder() : null, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
