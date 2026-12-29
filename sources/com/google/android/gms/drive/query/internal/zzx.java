package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzx> CREATOR = new n();
    public static final zzx g = new zzx("=");
    public static final zzx h = new zzx("and");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5190f;

    zzx(String str) {
        this.f5190f = str;
    }

    public final String W1() {
        return this.f5190f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzx.class != obj.getClass()) {
            return false;
        }
        zzx zzxVar = (zzx) obj;
        String str = this.f5190f;
        if (str == null) {
            if (zzxVar.f5190f != null) {
                return false;
            }
        } else if (!str.equals(zzxVar.f5190f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f5190f;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f5190f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
