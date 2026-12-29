package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class zzp<T> extends zza {
    public static final j CREATOR = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MetadataBundle f5187f;
    private final com.google.android.gms.drive.metadata.d<T> g;

    zzp(MetadataBundle metadataBundle) {
        this.f5187f = metadataBundle;
        this.g = (com.google.android.gms.drive.metadata.d) f.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F h1(g<F> gVar) {
        com.google.android.gms.drive.metadata.d<T> dVar = this.g;
        return gVar.r(dVar, ((Collection) this.f5187f.X1(dVar)).iterator().next());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5187f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
