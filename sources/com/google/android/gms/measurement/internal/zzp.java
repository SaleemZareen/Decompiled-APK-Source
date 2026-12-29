package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new w9();
    public final String A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7191f;
    public final String g;
    public final String h;
    public final String i;
    public final long j;
    public final long k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final long o;
    public final String p;
    public final long q;
    public final long r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final String v;
    public final Boolean w;
    public final long x;
    public final List<String> y;
    public final String z;

    zzp(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7191f = str;
        this.g = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.h = str3;
        this.o = j;
        this.i = str4;
        this.j = j2;
        this.k = j3;
        this.l = str5;
        this.m = z;
        this.n = z2;
        this.p = str6;
        this.q = j4;
        this.r = j5;
        this.s = i;
        this.t = z3;
        this.u = z4;
        this.v = str7;
        this.w = bool;
        this.x = j6;
        this.y = list;
        this.z = str8;
        this.A = str9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f7191f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 6, this.j);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 7, this.k);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 9, this.m);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 10, this.n);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 11, this.o);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 12, this.p, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 13, this.q);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 14, this.r);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 15, this.s);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 16, this.t);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 18, this.u);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 19, this.v, false);
        com.google.android.gms.common.internal.safeparcel.a.d(parcel, 21, this.w, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 22, this.x);
        com.google.android.gms.common.internal.safeparcel.a.v(parcel, 23, this.y, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 24, this.z, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 25, this.A, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    zzp(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        this.f7191f = str;
        this.g = str2;
        this.h = str3;
        this.o = j3;
        this.i = str4;
        this.j = j;
        this.k = j2;
        this.l = str5;
        this.m = z;
        this.n = z2;
        this.p = str6;
        this.q = j4;
        this.r = j5;
        this.s = i;
        this.t = z3;
        this.u = z4;
        this.v = str7;
        this.w = bool;
        this.x = j6;
        this.y = list;
        this.z = str8;
        this.A = str9;
    }
}
