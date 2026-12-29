package com.google.android.gms.drive;

import android.os.Parcel;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzu extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile transient boolean f5195f = false;

    protected abstract void W1(Parcel parcel, int i);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.n(!this.f5195f);
        this.f5195f = true;
        W1(parcel, i);
    }
}
