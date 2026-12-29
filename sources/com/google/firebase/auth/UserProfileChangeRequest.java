package com.google.firebase.auth;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class UserProfileChangeRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UserProfileChangeRequest> CREATOR = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7942f;
    private String g;
    private boolean h;
    private boolean i;
    private Uri j;

    UserProfileChangeRequest(String str, String str2, boolean z, boolean z2) {
        this.f7942f = str;
        this.g = str2;
        this.h = z;
        this.i = z2;
        this.j = TextUtils.isEmpty(str2) ? null : Uri.parse(str2);
    }

    public String A1() {
        return this.f7942f;
    }

    public Uri W1() {
        return this.j;
    }

    public final boolean X1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, A1(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.i);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public final String zza() {
        return this.g;
    }

    public final boolean zzc() {
        return this.i;
    }
}
