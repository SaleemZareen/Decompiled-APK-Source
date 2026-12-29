package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaa extends AbstractSafeParcelable implements com.google.android.gms.common.api.h {
    public static final Parcelable.Creator<zzaa> CREATOR;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f6270f;

    static {
        Status status = Status.k;
        CREATOR = new b();
    }

    public zzaa(Status status) {
        this.f6270f = status;
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.f6270f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f6270f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
