package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class zzn<T> extends zza {
    public static final i CREATOR = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MetadataBundle f5186f;
    private final com.google.android.gms.drive.metadata.a<T> g;

    zzn(MetadataBundle metadataBundle) {
        this.f5186f = metadataBundle;
        this.g = (com.google.android.gms.drive.metadata.a<T>) f.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F h1(g<F> gVar) {
        com.google.android.gms.drive.metadata.a<T> aVar = this.g;
        return gVar.q(aVar, this.f5186f.X1(aVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5186f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
