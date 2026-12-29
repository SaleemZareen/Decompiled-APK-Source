package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator<zzas> {
    static void a(zzas zzasVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, zzasVar.f7189f, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, zzasVar.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, zzasVar.h, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 5, zzasVar.i);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzas createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        zzaq zzaqVar = null;
        String strF2 = null;
        long jX = 0;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 3) {
                zzaqVar = (zzaq) SafeParcelReader.e(parcel, iT, zzaq.CREATOR);
            } else if (iL == 4) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.A(parcel, iT);
            } else {
                jX = SafeParcelReader.x(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzas(strF, zzaqVar, strF2, jX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzas[] newArray(int i) {
        return new zzas[i];
    }
}
