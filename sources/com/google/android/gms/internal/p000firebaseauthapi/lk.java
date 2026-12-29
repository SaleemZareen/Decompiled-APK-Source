package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class lk implements Parcelable.Creator<zzwt> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwt createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        long jX = 0;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 2:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 3:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 6:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 8:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzwt(strF, jX, zM, strF2, strF3, strF4, zM2, strF5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzwt[] newArray(int i) {
        return new zzwt[i];
    }
}
