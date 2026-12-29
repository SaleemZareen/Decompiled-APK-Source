package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements com.google.android.gms.common.api.h {
    public static final Parcelable.Creator<zaa> CREATOR = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f7195f;
    private int g;
    private Intent h;

    public zaa() {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.g == 0 ? Status.k : Status.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f7195f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    zaa(int i, int i2, Intent intent) {
        this.f7195f = i;
        this.g = i2;
        this.h = intent;
    }
}
