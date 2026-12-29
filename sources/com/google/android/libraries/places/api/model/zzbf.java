package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbf implements Parcelable.Creator<Place.Type> {
    zzbf() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.Type createFromParcel(Parcel parcel) {
        return Place.Type.valueOf(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.Type[] newArray(int i) {
        return new Place.Type[i];
    }
}
