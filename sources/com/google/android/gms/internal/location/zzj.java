package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.zzs;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final zzs f6273f;
    final List<ClientIdentity> g;
    final String h;
    static final List<ClientIdentity> i = Collections.emptyList();
    static final zzs j = new zzs();
    public static final Parcelable.Creator<zzj> CREATOR = new x();

    zzj(zzs zzsVar, List<ClientIdentity> list, String str) {
        this.f6273f = zzsVar;
        this.g = list;
        this.h = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzj)) {
            return false;
        }
        zzj zzjVar = (zzj) obj;
        return com.google.android.gms.common.internal.n.b(this.f6273f, zzjVar.f6273f) && com.google.android.gms.common.internal.n.b(this.g, zzjVar.g) && com.google.android.gms.common.internal.n.b(this.h, zzjVar.h);
    }

    public final int hashCode() {
        return this.f6273f.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6273f);
        String strValueOf2 = String.valueOf(this.g);
        String str = this.h;
        int length = String.valueOf(strValueOf).length();
        StringBuilder sb = new StringBuilder(length + 77 + String.valueOf(strValueOf2).length() + String.valueOf(str).length());
        sb.append("DeviceOrientationRequestInternal{deviceOrientationRequest=");
        sb.append(strValueOf);
        sb.append(", clients=");
        sb.append(strValueOf2);
        sb.append(", tag='");
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f6273f, i2, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
