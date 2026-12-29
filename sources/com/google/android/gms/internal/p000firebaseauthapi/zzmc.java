package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmc> CREATOR = new cd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6223f;
    private final PhoneAuthCredential g;

    public zzmc(String str, PhoneAuthCredential phoneAuthCredential) {
        this.f6223f = str;
        this.g = phoneAuthCredential;
    }

    public final PhoneAuthCredential W1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6223f, false);
        a.s(parcel, 2, this.g, i, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6223f;
    }
}
