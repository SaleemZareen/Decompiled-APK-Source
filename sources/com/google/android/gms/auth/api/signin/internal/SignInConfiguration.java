package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class SignInConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new v();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4646f;
    private final GoogleSignInOptions g;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        com.google.android.gms.common.internal.p.g(str);
        this.f4646f = str;
        this.g = googleSignInOptions;
    }

    public final GoogleSignInOptions W1() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f4646f.equals(signInConfiguration.f4646f)) {
            GoogleSignInOptions googleSignInOptions = this.g;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.g;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a aVar = new a();
        aVar.a(this.f4646f);
        aVar.a(this.g);
        return aVar.b();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f4646f, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 5, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
