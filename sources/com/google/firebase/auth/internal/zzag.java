package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzag extends MultiFactorSession {
    public static final Parcelable.Creator<zzag> CREATOR = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f8018f;
    private String g;
    private List<PhoneMultiFactorInfo> h;

    private zzag() {
    }

    public static zzag W1(List<MultiFactorInfo> list, String str) {
        com.google.android.gms.common.internal.p.k(list);
        com.google.android.gms.common.internal.p.g(str);
        zzag zzagVar = new zzag();
        zzagVar.h = new ArrayList();
        for (MultiFactorInfo multiFactorInfo : list) {
            if (multiFactorInfo instanceof PhoneMultiFactorInfo) {
                zzagVar.h.add((PhoneMultiFactorInfo) multiFactorInfo);
            }
        }
        zzagVar.g = str;
        return zzagVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f8018f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    zzag(String str, String str2, List<PhoneMultiFactorInfo> list) {
        this.f8018f = str;
        this.g = str2;
        this.h = list;
    }
}
