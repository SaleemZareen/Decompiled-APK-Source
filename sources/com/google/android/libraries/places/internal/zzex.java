package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzex implements Parcelable.Creator<zzey> {
    zzex() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzey createFromParcel(Parcel parcel) {
        return new zzey(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzey[] newArray(int i) {
        return new zzey[i];
    }
}
