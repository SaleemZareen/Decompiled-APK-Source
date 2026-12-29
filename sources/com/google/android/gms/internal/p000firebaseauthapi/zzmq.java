package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmq> CREATOR = new jd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzxg f6230f;

    public zzmq(zzxg zzxgVar) {
        this.f6230f = zzxgVar;
    }

    public final zzxg W1() {
        return this.f6230f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6230f, i, false);
        a.b(parcel, iA);
    }
}
