package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzma extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzma> CREATOR = new bd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6222f;
    private final zzxg g;

    public zzma(String str, zzxg zzxgVar) {
        this.f6222f = str;
        this.g = zzxgVar;
    }

    public final zzxg W1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6222f, false);
        a.s(parcel, 2, this.g, i, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6222f;
    }
}
