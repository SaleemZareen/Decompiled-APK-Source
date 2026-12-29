package com.google.firebase.dynamiclinks.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9062f;

    public zzr(String str) {
        this.f9062f = str;
    }

    public final String W1() {
        return this.f9062f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, W1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
