package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.ActionCodeSettings;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class vd implements Parcelable.Creator<zznm> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zznm createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        ActionCodeSettings actionCodeSettings = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 2) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 3) {
                SafeParcelReader.A(parcel, iT);
            } else {
                actionCodeSettings = (ActionCodeSettings) SafeParcelReader.e(parcel, iT, ActionCodeSettings.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zznm(strF, strF2, actionCodeSettings);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zznm[] newArray(int i) {
        return new zznm[i];
    }
}
