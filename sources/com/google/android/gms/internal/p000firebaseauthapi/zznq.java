package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.internal.v;
import com.google.firebase.auth.zze;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zznq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zznq> CREATOR = new xd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f6243f;
    final List<zzwk> g;
    final zze h;

    public zznq(String str, List<zzwk> list, zze zzeVar) {
        this.f6243f = str;
        this.g = list;
        this.h = zzeVar;
    }

    public final zze W1() {
        return this.h;
    }

    public final List<MultiFactorInfo> X1() {
        return v.b(this.g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6243f, false);
        a.x(parcel, 2, this.g, false);
        a.s(parcel, 3, this.h, i, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6243f;
    }
}
