package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.zze;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class yj implements Parcelable.Creator<zzvz> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzvz createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        long jX = 0;
        long jX2 = 0;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        zzwo zzwoVar = null;
        String strF5 = null;
        String strF6 = null;
        zze zzeVar = null;
        ArrayList arrayListJ = null;
        boolean zM = false;
        boolean zM2 = false;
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
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 5:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 6:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    zzwoVar = (zzwo) SafeParcelReader.e(parcel, iT, zzwo.CREATOR);
                    break;
                case 8:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    strF6 = SafeParcelReader.f(parcel, iT);
                    break;
                case 10:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 11:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 12:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 13:
                    zzeVar = (zze) SafeParcelReader.e(parcel, iT, zze.CREATOR);
                    break;
                case 14:
                    arrayListJ = SafeParcelReader.j(parcel, iT, zzwk.CREATOR);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzvz(strF, strF2, zM, strF3, strF4, zzwoVar, strF5, strF6, jX, jX2, zM2, zzeVar, arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzvz[] newArray(int i) {
        return new zzvz[i];
    }
}
