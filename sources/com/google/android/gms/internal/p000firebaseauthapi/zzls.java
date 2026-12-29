package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzls extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzls> CREATOR = new wc();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PhoneAuthCredential f6218f;
    private final String g;

    public zzls(PhoneAuthCredential phoneAuthCredential, String str) {
        this.f6218f = phoneAuthCredential;
        this.g = str;
    }

    public final PhoneAuthCredential W1() {
        return this.f6218f;
    }

    public final String X1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6218f, i, false);
        a.t(parcel, 2, this.g, false);
        a.b(parcel, iA);
    }
}
