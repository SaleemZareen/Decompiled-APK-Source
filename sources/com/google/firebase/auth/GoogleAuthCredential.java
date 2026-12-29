package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class GoogleAuthCredential extends AuthCredential {
    public static final Parcelable.Creator<GoogleAuthCredential> CREATOR = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7937f;
    private final String g;

    GoogleAuthCredential(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        Z1(str, "idToken");
        this.f7937f = str;
        Z1(str2, "accessToken");
        this.g = str2;
    }

    public static zzxg Y1(GoogleAuthCredential googleAuthCredential, String str) {
        com.google.android.gms.common.internal.p.k(googleAuthCredential);
        return new zzxg(googleAuthCredential.f7937f, googleAuthCredential.g, googleAuthCredential.W1(), null, null, null, str, null, null);
    }

    private static String Z1(String str, String str2) {
        if (str == null || !TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(str2.concat(" must not be empty"));
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String W1() {
        return "google.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new GoogleAuthCredential(this.f7937f, this.g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f7937f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
