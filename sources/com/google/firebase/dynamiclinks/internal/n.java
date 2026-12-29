package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator<zzo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo createFromParcel(Parcel parcel) {
        int iB = SafeParcelReader.B(parcel);
        Uri uri = null;
        Uri uri2 = null;
        ArrayList arrayListJ = null;
        while (parcel.dataPosition() < iB) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                uri = (Uri) SafeParcelReader.e(parcel, iT, Uri.CREATOR);
            } else if (iL == 2) {
                uri2 = (Uri) SafeParcelReader.e(parcel, iT, Uri.CREATOR);
            } else if (iL != 3) {
                SafeParcelReader.A(parcel, iT);
            } else {
                arrayListJ = SafeParcelReader.j(parcel, iT, zzr.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iB);
        return new zzo(uri, uri2, arrayListJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo[] newArray(int i) {
        return new zzo[i];
    }
}
