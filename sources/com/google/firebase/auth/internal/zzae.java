package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.auth.MultiFactorResolver;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.zze;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzae extends MultiFactorResolver {
    public static final Parcelable.Creator<zzae> CREATOR = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<PhoneMultiFactorInfo> f8017f = new ArrayList();
    private final zzag g;
    private final String h;
    private final zze i;
    private final zzx j;

    public zzae(List<PhoneMultiFactorInfo> list, zzag zzagVar, String str, zze zzeVar, zzx zzxVar) {
        for (PhoneMultiFactorInfo phoneMultiFactorInfo : list) {
            if (phoneMultiFactorInfo instanceof PhoneMultiFactorInfo) {
                this.f8017f.add(phoneMultiFactorInfo);
            }
        }
        com.google.android.gms.common.internal.p.k(zzagVar);
        this.g = zzagVar;
        com.google.android.gms.common.internal.p.g(str);
        this.h = str;
        this.i = zzeVar;
        this.j = zzxVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 1, this.f8017f, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 5, this.j, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
