package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzlq> CREATOR = new vc();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PhoneAuthCredential f6217f;
    private final String g;
    private final String h;

    public zzlq(PhoneAuthCredential phoneAuthCredential, String str, String str2) {
        this.f6217f = phoneAuthCredential;
        this.g = str;
        this.h = str2;
    }

    public final PhoneAuthCredential W1() {
        return this.f6217f;
    }

    public final String X1() {
        return this.g;
    }

    public final String Y1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6217f, i, false);
        a.t(parcel, 2, this.g, false);
        a.t(parcel, 3, this.h, false);
        a.b(parcel, iA);
    }
}
