package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbc> CREATOR = new r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f6272f;
    final zzba g;
    final com.google.android.gms.location.t h;
    final PendingIntent i;
    final com.google.android.gms.location.q j;
    final e k;

    zzbc(int i, zzba zzbaVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f6272f = i;
        this.g = zzbaVar;
        e cVar = null;
        this.h = iBinder == null ? null : com.google.android.gms.location.s.y2(iBinder);
        this.i = pendingIntent;
        this.j = iBinder2 == null ? null : com.google.android.gms.location.p.y2(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new c(iBinder3);
        }
        this.k = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.os.IBinder, com.google.android.gms.location.t] */
    public static zzbc W1(com.google.android.gms.location.t tVar, e eVar) {
        if (eVar == null) {
            eVar = null;
        }
        return new zzbc(2, null, tVar, null, null, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.os.IBinder, com.google.android.gms.location.q] */
    public static zzbc X1(com.google.android.gms.location.q qVar, e eVar) {
        if (eVar == null) {
            eVar = null;
        }
        return new zzbc(2, null, null, null, qVar, eVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f6272f);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.location.t tVar = this.h;
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 3, tVar == null ? null : tVar.asBinder(), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.i, i, false);
        com.google.android.gms.location.q qVar = this.j;
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 5, qVar == null ? null : qVar.asBinder(), false);
        e eVar = this.k;
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 6, eVar != null ? eVar.asBinder() : null, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
