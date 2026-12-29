package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    final String f4642f;
    private final GoogleSignInAccount g;

    @Deprecated
    final String h;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.g = googleSignInAccount;
        p.h(str, "8.3 and 8.4 SDKs require non-null email");
        this.f4642f = str;
        p.h(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.h = str2;
    }

    public final GoogleSignInAccount W1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.f4642f, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 7, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
