package com.google.android.gms.clearcut;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4702f;
    private final long g;
    private final long h;

    public zzc(boolean z, long j, long j2) {
        this.f4702f = z;
        this.g = j;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzc) {
            zzc zzcVar = (zzc) obj;
            if (this.f4702f == zzcVar.f4702f && this.g == zzcVar.g && this.h == zzcVar.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return n.c(Boolean.valueOf(this.f4702f), Long.valueOf(this.g), Long.valueOf(this.h));
    }

    public final String toString() {
        return "CollectForDebugParcelable[skipPersistentStorage: " + this.f4702f + ",collectForDebugStartTimeMillis: " + this.g + ",collectForDebugExpiryTimeMillis: " + this.h + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 1, this.f4702f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.h);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
