package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.drive.v0;
import com.google.android.gms.internal.drive.z3;

/* JADX INFO: loaded from: classes.dex */
public class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new zzb();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f5191f;
    private final long g;
    private final long h;
    private volatile String i = null;

    public zza(long j, long j2, long j3) {
        p.a(j != -1);
        p.a(j2 != -1);
        p.a(j3 != -1);
        this.f5191f = j;
        this.g = j2;
        this.h = j3;
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zza.class) {
            zza zzaVar = (zza) obj;
            if (zzaVar.g == this.g && zzaVar.h == this.h && zzaVar.f5191f == this.f5191f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String strValueOf = String.valueOf(this.f5191f);
        String strValueOf2 = String.valueOf(this.g);
        String strValueOf3 = String.valueOf(this.h);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length());
        sb.append(strValueOf);
        sb.append(strValueOf2);
        sb.append(strValueOf3);
        return sb.toString().hashCode();
    }

    public String toString() {
        if (this.i == null) {
            v0.a aVarV = v0.v();
            aVarV.u(1);
            aVarV.r(this.f5191f);
            aVarV.s(this.g);
            aVarV.t(this.h);
            String strValueOf = String.valueOf(Base64.encodeToString(((v0) ((z3) aVarV.c1())).b(), 10));
            this.i = strValueOf.length() != 0 ? "ChangeSequenceNumber:".concat(strValueOf) : new String("ChangeSequenceNumber:");
        }
        return this.i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.f5191f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
