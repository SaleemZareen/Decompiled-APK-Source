package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5194f;
    private int g;
    private String h;
    private String i;
    private int j;
    private boolean k;

    public zzr(String str, int i, String str2, String str3, int i2, boolean z) {
        this.f5194f = str;
        this.g = i;
        this.h = str2;
        this.i = str3;
        this.j = i2;
        this.k = z;
    }

    private static boolean W1(int i) {
        switch (i) {
            case 256:
            case 257:
            case 258:
                return true;
            default:
                return false;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzr.class) {
            if (obj == this) {
                return true;
            }
            zzr zzrVar = (zzr) obj;
            if (n.b(this.f5194f, zzrVar.f5194f) && this.g == zzrVar.g && this.j == zzrVar.j && this.k == zzrVar.k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return n.c(this.f5194f, Integer.valueOf(this.g), Integer.valueOf(this.j), Boolean.valueOf(this.k));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, !W1(this.g) ? null : this.f5194f, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, !W1(this.g) ? -1 : this.g);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, this.i, false);
        int i2 = this.j;
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 6, i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 ? i2 : -1);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 7, this.k);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
