package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class mj implements Parcelable.Creator<zzvl> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzvl createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        zzxe zzxeVar = null;
        ArrayList<String> arrayListH = null;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 6:
                    zzxeVar = (zzxe) SafeParcelReader.e(parcel, iT, zzxe.CREATOR);
                    break;
                case 7:
                    arrayListH = SafeParcelReader.h(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzvl(strF, zM, strF2, zM2, zzxeVar, arrayListH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzvl[] newArray(int i) {
        return new zzvl[i];
    }
}
