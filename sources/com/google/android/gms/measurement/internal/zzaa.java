package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaa> CREATOR = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7187f;
    public String g;
    public zzkg h;
    public long i;
    public boolean j;
    public String k;
    public final zzas l;
    public long m;
    public zzas n;
    public final long o;
    public final zzas p;

    zzaa(zzaa zzaaVar) {
        com.google.android.gms.common.internal.p.k(zzaaVar);
        this.f7187f = zzaaVar.f7187f;
        this.g = zzaaVar.g;
        this.h = zzaaVar.h;
        this.i = zzaaVar.i;
        this.j = zzaaVar.j;
        this.k = zzaaVar.k;
        this.l = zzaaVar.l;
        this.m = zzaaVar.m;
        this.n = zzaaVar.n;
        this.o = zzaaVar.o;
        this.p = zzaaVar.p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f7187f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 5, this.i);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 6, this.j);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 8, this.l, i, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 9, this.m);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 10, this.n, i, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 11, this.o);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 12, this.p, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    zzaa(String str, String str2, zzkg zzkgVar, long j, boolean z, String str3, zzas zzasVar, long j2, zzas zzasVar2, long j3, zzas zzasVar3) {
        this.f7187f = str;
        this.g = str2;
        this.h = zzkgVar;
        this.i = j;
        this.j = z;
        this.k = str3;
        this.l = zzasVar;
        this.m = j2;
        this.n = zzasVar2;
        this.o = j3;
        this.p = zzasVar3;
    }
}
