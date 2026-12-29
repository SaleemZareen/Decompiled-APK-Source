package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzz extends zza {
    public static final Parcelable.Creator<zzz> CREATOR = new a();

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F h1(g<F> gVar) {
        return gVar.o();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, com.google.android.gms.common.internal.safeparcel.a.a(parcel));
    }
}
