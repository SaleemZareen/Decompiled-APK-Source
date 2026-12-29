package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShareMedia implements Parcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f4017f;

    ShareMedia(Parcel parcel) {
        this.f4017f = parcel.readBundle();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f4017f);
    }
}
