package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.query.Filter;

/* JADX INFO: loaded from: classes.dex */
public class FilterHolder extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FilterHolder> CREATOR = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzb<?> f5181f;
    private final zzd g;
    private final zzr h;
    private final zzv i;
    private final zzp<?> j;
    private final zzt k;
    private final zzn l;
    private final zzl m;
    private final zzz n;
    private final Filter o;

    FilterHolder(zzb<?> zzbVar, zzd zzdVar, zzr zzrVar, zzv zzvVar, zzp<?> zzpVar, zzt zztVar, zzn<?> zznVar, zzl zzlVar, zzz zzzVar) {
        this.f5181f = zzbVar;
        this.g = zzdVar;
        this.h = zzrVar;
        this.i = zzvVar;
        this.j = zzpVar;
        this.k = zztVar;
        this.l = zznVar;
        this.m = zzlVar;
        this.n = zzzVar;
        if (zzbVar != null) {
            this.o = zzbVar;
            return;
        }
        if (zzdVar != null) {
            this.o = zzdVar;
            return;
        }
        if (zzrVar != null) {
            this.o = zzrVar;
            return;
        }
        if (zzvVar != null) {
            this.o = zzvVar;
            return;
        }
        if (zzpVar != null) {
            this.o = zzpVar;
            return;
        }
        if (zztVar != null) {
            this.o = zztVar;
            return;
        }
        if (zznVar != null) {
            this.o = zznVar;
        } else if (zzlVar != null) {
            this.o = zzlVar;
        } else {
            if (zzzVar == null) {
                throw new IllegalArgumentException("At least one filter must be set.");
            }
            this.o = zzzVar;
        }
    }

    public final Filter W1() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5181f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 5, this.j, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 6, this.k, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 7, this.l, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 8, this.m, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 9, this.n, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public FilterHolder(Filter filter) {
        p.l(filter, "Null filter.");
        zzb<?> zzbVar = filter instanceof zzb ? (zzb) filter : null;
        this.f5181f = zzbVar;
        zzd zzdVar = filter instanceof zzd ? (zzd) filter : null;
        this.g = zzdVar;
        zzr zzrVar = filter instanceof zzr ? (zzr) filter : null;
        this.h = zzrVar;
        zzv zzvVar = filter instanceof zzv ? (zzv) filter : null;
        this.i = zzvVar;
        zzp<?> zzpVar = filter instanceof zzp ? (zzp) filter : null;
        this.j = zzpVar;
        zzt zztVar = filter instanceof zzt ? (zzt) filter : null;
        this.k = zztVar;
        zzn zznVar = filter instanceof zzn ? (zzn) filter : null;
        this.l = zznVar;
        zzl zzlVar = filter instanceof zzl ? (zzl) filter : null;
        this.m = zzlVar;
        zzz zzzVar = filter instanceof zzz ? (zzz) filter : null;
        this.n = zzzVar;
        if (zzbVar == null && zzdVar == null && zzrVar == null && zzvVar == null && zzpVar == null && zztVar == null && zznVar == null && zzlVar == null && zzzVar == null) {
            throw new IllegalArgumentException("Invalid filter type.");
        }
        this.o = filter;
    }
}
