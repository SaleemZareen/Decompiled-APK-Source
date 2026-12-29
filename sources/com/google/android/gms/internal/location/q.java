package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator<zzba> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzba createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        List<ClientIdentity> listJ = zzba.q;
        LocationRequest locationRequest = null;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        long jX = Long.MAX_VALUE;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        boolean zM5 = false;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL != 1) {
                switch (iL) {
                    case 5:
                        listJ = SafeParcelReader.j(parcel, iT, ClientIdentity.CREATOR);
                        break;
                    case 6:
                        strF = SafeParcelReader.f(parcel, iT);
                        break;
                    case 7:
                        zM = SafeParcelReader.m(parcel, iT);
                        break;
                    case 8:
                        zM2 = SafeParcelReader.m(parcel, iT);
                        break;
                    case 9:
                        zM3 = SafeParcelReader.m(parcel, iT);
                        break;
                    case 10:
                        strF2 = SafeParcelReader.f(parcel, iT);
                        break;
                    case 11:
                        zM4 = SafeParcelReader.m(parcel, iT);
                        break;
                    case 12:
                        zM5 = SafeParcelReader.m(parcel, iT);
                        break;
                    case 13:
                        strF3 = SafeParcelReader.f(parcel, iT);
                        break;
                    case 14:
                        jX = SafeParcelReader.x(parcel, iT);
                        break;
                    default:
                        SafeParcelReader.A(parcel, iT);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.e(parcel, iT, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzba(locationRequest, listJ, strF, zM, zM2, zM3, strF2, zM4, zM5, strF3, jX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzba[] newArray(int i) {
        return new zzba[i];
    }
}
