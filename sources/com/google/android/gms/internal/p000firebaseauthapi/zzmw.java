package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.EmailAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmw> CREATOR = new md();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EmailAuthCredential f6233f;

    public zzmw(EmailAuthCredential emailAuthCredential) {
        this.f6233f = emailAuthCredential;
    }

    public final EmailAuthCredential W1() {
        return this.f6233f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 1, this.f6233f, i, false);
        a.b(parcel, iA);
    }
}
