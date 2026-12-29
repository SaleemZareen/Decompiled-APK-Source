package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class TwitterAuthCredential extends AuthCredential {
    public static final Parcelable.Creator<TwitterAuthCredential> CREATOR = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7941f;
    private String g;

    TwitterAuthCredential(String str, String str2) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7941f = str;
        com.google.android.gms.common.internal.p.g(str2);
        this.g = str2;
    }

    public static zzxg Y1(TwitterAuthCredential twitterAuthCredential, String str) {
        com.google.android.gms.common.internal.p.k(twitterAuthCredential);
        return new zzxg(null, twitterAuthCredential.f7941f, twitterAuthCredential.W1(), null, twitterAuthCredential.g, null, str, null, null);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String W1() {
        return "twitter.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new TwitterAuthCredential(this.f7941f, this.g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f7941f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
