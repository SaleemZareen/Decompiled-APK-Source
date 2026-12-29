package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zzec implements Parcelable {
    FRAGMENT,
    INTENT;

    public static final Parcelable.Creator<zzec> CREATOR = new Parcelable.Creator<zzec>() { // from class: com.google.android.libraries.places.internal.zzeb
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ zzec createFromParcel(Parcel parcel) {
            return zzec.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ zzec[] newArray(int i) {
            return new zzec[i];
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
