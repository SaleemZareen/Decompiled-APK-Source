package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator<DynamicLinkData> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DynamicLinkData createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        String strF = null;
        String strF2 = null;
        Bundle bundleA = null;
        Uri uri = null;
        long jX = 0;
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
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 4:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 5:
                    bundleA = SafeParcelReader.a(parcel, iT);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.e(parcel, iT, Uri.CREATOR);
                    break;
                default:
                    SafeParcelReader.A(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new DynamicLinkData(strF, strF2, iV, jX, bundleA, uri);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DynamicLinkData[] newArray(int i) {
        return new DynamicLinkData[i];
    }
}
