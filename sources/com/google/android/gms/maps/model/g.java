package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable.Creator<MarkerOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MarkerOptions createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        LatLng latLng = null;
        String strF = null;
        String strF2 = null;
        IBinder iBinderU = null;
        float fR = 0.0f;
        float fR2 = 0.0f;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        float fR3 = 0.0f;
        float fR4 = 0.5f;
        float fR5 = 0.0f;
        float fR6 = 1.0f;
        float fR7 = 0.0f;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.e(parcel, iT, LatLng.CREATOR);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    iBinderU = SafeParcelReader.u(parcel, iT);
                    break;
                case 6:
                    fR = SafeParcelReader.r(parcel, iT);
                    break;
                case 7:
                    fR2 = SafeParcelReader.r(parcel, iT);
                    break;
                case 8:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 9:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 10:
                    zM3 = SafeParcelReader.m(parcel, iT);
                    break;
                case 11:
                    fR3 = SafeParcelReader.r(parcel, iT);
                    break;
                case 12:
                    fR4 = SafeParcelReader.r(parcel, iT);
                    break;
                case 13:
                    fR5 = SafeParcelReader.r(parcel, iT);
                    break;
                case 14:
                    fR6 = SafeParcelReader.r(parcel, iT);
                    break;
                case 15:
                    fR7 = SafeParcelReader.r(parcel, iT);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new MarkerOptions(latLng, strF, strF2, iBinderU, fR, fR2, zM, zM2, zM3, fR3, fR4, fR5, fR6, fR7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MarkerOptions[] newArray(int i) {
        return new MarkerOptions[i];
    }
}
