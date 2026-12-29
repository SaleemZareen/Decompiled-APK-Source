package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.UserProfileChangeRequest;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zznk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zznk> CREATOR = new ud();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final UserProfileChangeRequest f6240f;
    private final String g;

    public zznk(UserProfileChangeRequest userProfileChangeRequest, String str) {
        this.f6240f = userProfileChangeRequest;
        this.g = str;
    }

    public final UserProfileChangeRequest W1() {
        return this.f6240f;
    }

    public final String X1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6240f, i, false);
        a.t(parcel, 2, this.g, false);
        a.b(parcel, iA);
    }
}
