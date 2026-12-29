package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class FacebookAuthCredential extends AuthCredential {
    public static final Parcelable.Creator<FacebookAuthCredential> CREATOR = new t();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7929f;

    FacebookAuthCredential(String str) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7929f = str;
    }

    public static zzxg Y1(FacebookAuthCredential facebookAuthCredential, String str) {
        com.google.android.gms.common.internal.p.k(facebookAuthCredential);
        return new zzxg(null, facebookAuthCredential.f7929f, facebookAuthCredential.W1(), null, null, null, str, null, null);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String W1() {
        return "facebook.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new FacebookAuthCredential(this.f7929f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f7929f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
