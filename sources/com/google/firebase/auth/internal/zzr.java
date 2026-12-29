package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.zze;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzr implements AuthResult {
    public static final Parcelable.Creator<zzr> CREATOR = new m0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zzx f8021f;
    private zzp g;
    private zze h;

    public zzr(zzx zzxVar) {
        com.google.android.gms.common.internal.p.k(zzxVar);
        zzx zzxVar2 = zzxVar;
        this.f8021f = zzxVar2;
        List<zzt> listO2 = zzxVar2.o2();
        this.g = null;
        for (int i = 0; i < listO2.size(); i++) {
            if (!TextUtils.isEmpty(listO2.get(i).zza())) {
                this.g = new zzp(listO2.get(i).I1(), listO2.get(i).zza(), zzxVar.r2());
            }
        }
        if (this.g == null) {
            this.g = new zzp(zzxVar.r2());
        }
        this.h = zzxVar.t2();
    }

    zzr(zzx zzxVar, zzp zzpVar, zze zzeVar) {
        this.f8021f = zzxVar;
        this.g = zzpVar;
        this.h = zzeVar;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final FirebaseUser M0() {
        return this.f8021f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f8021f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
