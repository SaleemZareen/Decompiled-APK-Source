package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbd implements Parcelable.Creator<Place.BusinessStatus> {
    zzbd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.BusinessStatus createFromParcel(Parcel parcel) {
        return Place.BusinessStatus.valueOf(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.BusinessStatus[] newArray(int i) {
        return new Place.BusinessStatus[i];
    }
}
