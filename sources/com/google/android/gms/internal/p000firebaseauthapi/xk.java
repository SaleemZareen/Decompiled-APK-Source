package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class xk implements Parcelable.Creator<zzxg> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzxg createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        String strF8 = null;
        String strF9 = null;
        String strF10 = null;
        String strF11 = null;
        String strF12 = null;
        String strF13 = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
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
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 6:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    strF6 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    strF7 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    strF8 = SafeParcelReader.f(parcel, iT);
                    break;
                case 10:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 11:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 12:
                    strF9 = SafeParcelReader.f(parcel, iT);
                    break;
                case 13:
                    strF10 = SafeParcelReader.f(parcel, iT);
                    break;
                case 14:
                    strF11 = SafeParcelReader.f(parcel, iT);
                    break;
                case 15:
                    strF12 = SafeParcelReader.f(parcel, iT);
                    break;
                case 16:
                    zM3 = SafeParcelReader.m(parcel, iT);
                    break;
                case 17:
                    strF13 = SafeParcelReader.f(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzxg(strF, strF2, strF3, strF4, strF5, strF6, strF7, strF8, zM, zM2, strF9, strF10, strF11, strF12, zM3, strF13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzxg[] newArray(int i) {
        return new zzxg[i];
    }
}
