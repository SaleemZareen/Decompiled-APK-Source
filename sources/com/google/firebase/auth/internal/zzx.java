package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.FirebaseUserMetadata;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.zze;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzx extends FirebaseUser {
    public static final Parcelable.Creator<zzx> CREATOR = new p0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zzwg f8023f;
    private zzt g;
    private final String h;
    private String i;
    private List<zzt> j;
    private List<String> k;
    private String l;
    private Boolean m;
    private zzz n;
    private boolean o;
    private zze p;
    private zzbb q;

    public zzx(com.google.firebase.c cVar, List<? extends com.google.firebase.auth.g> list) {
        com.google.android.gms.common.internal.p.k(cVar);
        this.h = cVar.l();
        this.i = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.l = "2";
        d2(list);
    }

    @Override // com.google.firebase.auth.g
    public final String A1() {
        return this.g.A1();
    }

    @Override // com.google.firebase.auth.g
    public final String I1() {
        return this.g.I1();
    }

    @Override // com.google.firebase.auth.g
    public final String S0() {
        return this.g.S0();
    }

    @Override // com.google.firebase.auth.FirebaseUser, com.google.firebase.auth.g
    public final String V() {
        return this.g.V();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final /* bridge */ /* synthetic */ com.google.firebase.auth.d W1() {
        return new d(this);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final List<? extends com.google.firebase.auth.g> X1() {
        return this.j;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final String Y1() {
        Map map;
        zzwg zzwgVar = this.f8023f;
        if (zzwgVar == null || zzwgVar.Z1() == null || (map = (Map) t.a(this.f8023f.Z1()).a().get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final boolean Z1() {
        Boolean bool = this.m;
        if (bool == null || bool.booleanValue()) {
            zzwg zzwgVar = this.f8023f;
            String strB = zzwgVar != null ? t.a(zzwgVar.Z1()).b() : BuildConfig.FLAVOR;
            boolean z = false;
            if (this.j.size() <= 1 && (strB == null || !strB.equals("custom"))) {
                z = true;
            }
            this.m = Boolean.valueOf(z);
        }
        return this.m.booleanValue();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final List<String> c2() {
        return this.k;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final FirebaseUser d2(List<? extends com.google.firebase.auth.g> list) {
        com.google.android.gms.common.internal.p.k(list);
        this.j = new ArrayList(list.size());
        this.k = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            com.google.firebase.auth.g gVar = list.get(i);
            if (gVar.I1().equals("firebase")) {
                this.g = (zzt) gVar;
            } else {
                this.k.add(gVar.I1());
            }
            this.j.add((zzt) gVar);
        }
        if (this.g == null) {
            this.g = this.j.get(0);
        }
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final /* bridge */ /* synthetic */ FirebaseUser e2() {
        m2();
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final com.google.firebase.c f2() {
        return com.google.firebase.c.k(this.h);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final zzwg g2() {
        return this.f8023f;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void h2(zzwg zzwgVar) {
        com.google.android.gms.common.internal.p.k(zzwgVar);
        this.f8023f = zzwgVar;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final String i2() {
        return this.f8023f.d2();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final String j2() {
        return this.f8023f.Z1();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void k2(List<MultiFactorInfo> list) {
        Parcelable.Creator<zzbb> creator = zzbb.CREATOR;
        zzbb zzbbVar = null;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (MultiFactorInfo multiFactorInfo : list) {
                if (multiFactorInfo instanceof PhoneMultiFactorInfo) {
                    arrayList.add((PhoneMultiFactorInfo) multiFactorInfo);
                }
            }
            zzbbVar = new zzbb(arrayList);
        }
        this.q = zzbbVar;
    }

    public final FirebaseUserMetadata l2() {
        return this.n;
    }

    public final zzx m2() {
        this.m = Boolean.FALSE;
        return this;
    }

    public final zzx n2(String str) {
        this.l = str;
        return this;
    }

    public final List<zzt> o2() {
        return this.j;
    }

    public final void p2(zzz zzzVar) {
        this.n = zzzVar;
    }

    public final void q2(boolean z) {
        this.o = z;
    }

    public final boolean r2() {
        return this.o;
    }

    public final void s2(zze zzeVar) {
        this.p = zzeVar;
    }

    public final zze t2() {
        return this.p;
    }

    public final List<MultiFactorInfo> u2() {
        zzbb zzbbVar = this.q;
        return zzbbVar != null ? zzbbVar.W1() : new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f8023f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 5, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.v(parcel, 6, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.d(parcel, 8, Boolean.valueOf(Z1()), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 9, this.n, i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 10, this.o);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 11, this.p, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 12, this.q, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    zzx(zzwg zzwgVar, zzt zztVar, String str, String str2, List<zzt> list, List<String> list2, String str3, Boolean bool, zzz zzzVar, boolean z, zze zzeVar, zzbb zzbbVar) {
        this.f8023f = zzwgVar;
        this.g = zztVar;
        this.h = str;
        this.i = str2;
        this.j = list;
        this.k = list2;
        this.l = str3;
        this.m = bool;
        this.n = zzzVar;
        this.o = z;
        this.p = zzeVar;
        this.q = zzbbVar;
    }
}
