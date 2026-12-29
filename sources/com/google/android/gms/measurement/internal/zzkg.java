package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzkg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkg> CREATOR = new m9();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7190f;
    public final String g;
    public final long h;
    public final Long i;
    public final String j;
    public final String k;
    public final Double l;

    zzkg(int i, String str, long j, Long l, Float f2, String str2, String str3, Double d2) {
        this.f7190f = i;
        this.g = str;
        this.h = j;
        this.i = l;
        if (i == 1) {
            this.l = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
        } else {
            this.l = d2;
        }
        this.j = str2;
        this.k = str3;
    }

    public final Object W1() {
        Long l = this.i;
        if (l != null) {
            return l;
        }
        Double d2 = this.l;
        if (d2 != null) {
            return d2;
        }
        String str = this.j;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        m9.a(this, parcel, i);
    }

    zzkg(n9 n9Var) {
        this(n9Var.f6990c, n9Var.f6991d, n9Var.f6992e, n9Var.f6989b);
    }

    zzkg(String str, long j, Object obj, String str2) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7190f = 2;
        this.g = str;
        this.h = j;
        this.k = str2;
        if (obj == null) {
            this.i = null;
            this.l = null;
            this.j = null;
            return;
        }
        if (obj instanceof Long) {
            this.i = (Long) obj;
            this.l = null;
            this.j = null;
        } else if (obj instanceof String) {
            this.i = null;
            this.l = null;
            this.j = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.i = null;
                this.l = (Double) obj;
                this.j = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
