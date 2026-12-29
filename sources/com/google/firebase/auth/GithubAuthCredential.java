package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class GithubAuthCredential extends AuthCredential {
    public static final Parcelable.Creator<GithubAuthCredential> CREATOR = new a0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7936f;

    GithubAuthCredential(String str) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7936f = str;
    }

    public static zzxg Y1(GithubAuthCredential githubAuthCredential, String str) {
        com.google.android.gms.common.internal.p.k(githubAuthCredential);
        return new zzxg(null, githubAuthCredential.f7936f, githubAuthCredential.W1(), null, null, null, str, null, null);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String W1() {
        return "github.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new GithubAuthCredential(this.f7936f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f7936f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
