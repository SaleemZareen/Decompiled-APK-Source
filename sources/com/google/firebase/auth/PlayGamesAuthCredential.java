package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class PlayGamesAuthCredential extends AuthCredential {
    public static final Parcelable.Creator<PlayGamesAuthCredential> CREATOR = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7940f;

    PlayGamesAuthCredential(String str) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7940f = str;
    }

    public static zzxg Y1(PlayGamesAuthCredential playGamesAuthCredential, String str) {
        com.google.android.gms.common.internal.p.k(playGamesAuthCredential);
        return new zzxg(null, null, playGamesAuthCredential.W1(), null, null, playGamesAuthCredential.f7940f, str, null, null);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String W1() {
        return "playgames.google.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    public final AuthCredential X1() {
        return new PlayGamesAuthCredential(this.f7940f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f7940f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
