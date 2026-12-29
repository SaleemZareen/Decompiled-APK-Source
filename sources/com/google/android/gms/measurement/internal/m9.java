package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class m9 implements Parcelable.Creator<zzkg> {
    static void a(zzkg zzkgVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, zzkgVar.f7190f);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, zzkgVar.g, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, zzkgVar.h);
        com.google.android.gms.common.internal.safeparcel.a.r(parcel, 4, zzkgVar.i, false);
        com.google.android.gms.common.internal.safeparcel.a.l(parcel, 5, null, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, zzkgVar.j, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, zzkgVar.k, false);
        com.google.android.gms.common.internal.safeparcel.a.j(parcel, 8, zzkgVar.l, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzkg createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        Long lY = null;
        Float fS = null;
        String strF2 = null;
        String strF3 = null;
        Double dQ = null;
        long jX = 0;
        int iV = 0;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 4:
                    lY = SafeParcelReader.y(parcel, iT);
                    break;
                case 5:
                    fS = SafeParcelReader.s(parcel, iT);
                    break;
                case 6:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    dQ = SafeParcelReader.q(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzkg(iV, strF, jX, lY, fS, strF2, strF3, dQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzkg[] newArray(int i) {
        return new zzkg[i];
    }
}
