package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator<ActionCodeSettings> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ActionCodeSettings createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        boolean zM = false;
        boolean zM2 = false;
        int iV = 0;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 2:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 6:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 8:
                    strF6 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 10:
                    strF7 = SafeParcelReader.f(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new ActionCodeSettings(strF, strF2, strF3, strF4, zM, strF5, zM2, strF6, iV, strF7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ActionCodeSettings[] newArray(int i) {
        return new ActionCodeSettings[i];
    }
}
