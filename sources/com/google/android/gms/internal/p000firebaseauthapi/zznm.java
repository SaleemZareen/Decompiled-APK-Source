package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.ActionCodeSettings;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zznm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zznm> CREATOR = new vd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6241f;
    private final String g;
    private final ActionCodeSettings h;

    public zznm(String str, String str2, ActionCodeSettings actionCodeSettings) {
        this.f6241f = str;
        this.g = str2;
        this.h = actionCodeSettings;
    }

    public final String W1() {
        return this.g;
    }

    public final ActionCodeSettings X1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6241f, false);
        a.t(parcel, 2, this.g, false);
        a.s(parcel, 3, this.h, i, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6241f;
    }
}
