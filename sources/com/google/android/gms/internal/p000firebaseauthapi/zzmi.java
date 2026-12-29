package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.ActionCodeSettings;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmi> CREATOR = new fd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6226f;
    private final ActionCodeSettings g;
    private final String h;

    public zzmi(String str, ActionCodeSettings actionCodeSettings, String str2) {
        this.f6226f = str;
        this.g = actionCodeSettings;
        this.h = str2;
    }

    public final ActionCodeSettings W1() {
        return this.g;
    }

    public final String X1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6226f, false);
        a.s(parcel, 2, this.g, i, false);
        a.t(parcel, 3, this.h, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6226f;
    }
}
