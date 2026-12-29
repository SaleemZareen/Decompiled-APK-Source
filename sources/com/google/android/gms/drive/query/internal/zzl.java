package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzl extends zza {
    public static final Parcelable.Creator<zzl> CREATOR = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5185f;

    public zzl(String str) {
        this.f5185f = str;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F h1(g<F> gVar) {
        return gVar.u(this.f5185f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f5185f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
