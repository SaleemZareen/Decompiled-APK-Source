package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator<zzaa> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzaa createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 0;
        long jX2 = 0;
        long jX3 = 0;
        String strF = null;
        String strF2 = null;
        zzkg zzkgVar = null;
        String strF3 = null;
        zzas zzasVar = null;
        zzas zzasVar2 = null;
        zzas zzasVar3 = null;
        boolean zM = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    zzkgVar = (zzkg) SafeParcelReader.e(parcel, iT, zzkg.CREATOR);
                    break;
                case 5:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 6:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    zzasVar = (zzas) SafeParcelReader.e(parcel, iT, zzas.CREATOR);
                    break;
                case 9:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 10:
                    zzasVar2 = (zzas) SafeParcelReader.e(parcel, iT, zzas.CREATOR);
                    break;
                case 11:
                    jX3 = SafeParcelReader.x(parcel, iT);
                    break;
                case 12:
                    zzasVar3 = (zzas) SafeParcelReader.e(parcel, iT, zzas.CREATOR);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzaa(strF, strF2, zzkgVar, jX, zM, strF3, zzasVar, jX2, zzasVar2, jX3, zzasVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzaa[] newArray(int i) {
        return new zzaa[i];
    }
}
