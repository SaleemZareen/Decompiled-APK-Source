package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzwb> CREATOR = new zj();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<zzvz> f6247f;

    public zzwb() {
        this.f6247f = new ArrayList();
    }

    public static zzwb X1(zzwb zzwbVar) {
        p.k(zzwbVar);
        List<zzvz> list = zzwbVar.f6247f;
        zzwb zzwbVar2 = new zzwb();
        if (list != null && !list.isEmpty()) {
            zzwbVar2.f6247f.addAll(list);
        }
        return zzwbVar2;
    }

    public final List<zzvz> W1() {
        return this.f6247f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.x(parcel, 2, this.f6247f, false);
        a.b(parcel, iA);
    }

    zzwb(List<zzvz> list) {
        List<zzvz> listUnmodifiableList;
        if (list == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        this.f6247f = listUnmodifiableList;
    }
}
