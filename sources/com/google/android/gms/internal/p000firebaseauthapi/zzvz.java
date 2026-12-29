package com.google.android.gms.internal.p000firebaseauthapi;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.firebase.auth.zze;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzvz> CREATOR = new yj();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6246f;
    private String g;
    private boolean h;
    private String i;
    private String j;
    private zzwo k;
    private String l;
    private String m;
    private long n;
    private long o;
    private boolean p;
    private zze q;
    private List<zzwk> r;

    public zzvz() {
        this.k = new zzwo();
    }

    public final boolean W1() {
        return this.h;
    }

    public final String X1() {
        return this.f6246f;
    }

    public final String Y1() {
        return this.i;
    }

    public final Uri Z1() {
        if (TextUtils.isEmpty(this.j)) {
            return null;
        }
        return Uri.parse(this.j);
    }

    public final String a2() {
        return this.m;
    }

    public final long b2() {
        return this.n;
    }

    public final long c2() {
        return this.o;
    }

    public final boolean d2() {
        return this.p;
    }

    public final zzvz e2(String str) {
        this.g = str;
        return this;
    }

    public final zzvz f2(String str) {
        this.i = str;
        return this;
    }

    public final zzvz g2(String str) {
        this.j = str;
        return this;
    }

    public final zzvz h2(String str) {
        p.g(str);
        this.l = str;
        return this;
    }

    public final zzvz i2(List<zzwm> list) {
        p.k(list);
        zzwo zzwoVar = new zzwo();
        this.k = zzwoVar;
        zzwoVar.W1().addAll(list);
        return this;
    }

    public final zzvz j2(boolean z) {
        this.p = z;
        return this;
    }

    public final List<zzwm> k2() {
        return this.k.W1();
    }

    public final zzwo l2() {
        return this.k;
    }

    public final zze m2() {
        return this.q;
    }

    public final zzvz n2(zze zzeVar) {
        this.q = zzeVar;
        return this;
    }

    public final List<zzwk> o2() {
        return this.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6246f, false);
        a.t(parcel, 3, this.g, false);
        a.c(parcel, 4, this.h);
        a.t(parcel, 5, this.i, false);
        a.t(parcel, 6, this.j, false);
        a.s(parcel, 7, this.k, i, false);
        a.t(parcel, 8, this.l, false);
        a.t(parcel, 9, this.m, false);
        a.q(parcel, 10, this.n);
        a.q(parcel, 11, this.o);
        a.c(parcel, 12, this.p);
        a.s(parcel, 13, this.q, i, false);
        a.x(parcel, 14, this.r, false);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.g;
    }

    public zzvz(String str, String str2, boolean z, String str3, String str4, zzwo zzwoVar, String str5, String str6, long j, long j2, boolean z2, zze zzeVar, List<zzwk> list) {
        zzwo zzwoVarX1;
        this.f6246f = str;
        this.g = str2;
        this.h = z;
        this.i = str3;
        this.j = str4;
        if (zzwoVar == null) {
            zzwoVarX1 = new zzwo();
        } else {
            zzwoVarX1 = zzwo.X1(zzwoVar);
        }
        this.k = zzwoVarX1;
        this.l = str5;
        this.m = str6;
        this.n = j;
        this.o = j2;
        this.p = z2;
        this.q = zzeVar;
        this.r = list == null ? new ArrayList<>() : list;
    }
}
