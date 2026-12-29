package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7189f;
    public final zzaq g;
    public final String h;
    public final long i;

    zzas(zzas zzasVar, long j) {
        com.google.android.gms.common.internal.p.k(zzasVar);
        this.f7189f = zzasVar.f7189f;
        this.g = zzasVar.g;
        this.h = zzasVar.h;
        this.i = j;
    }

    public final String toString() {
        String str = this.h;
        String str2 = this.f7189f;
        String strValueOf = String.valueOf(this.g);
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(str2).length() + String.valueOf(strValueOf).length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        r.a(this, parcel, i);
    }

    public zzas(String str, zzaq zzaqVar, String str2, long j) {
        this.f7189f = str;
        this.g = zzaqVar;
        this.h = str2;
        this.i = j;
    }
}
