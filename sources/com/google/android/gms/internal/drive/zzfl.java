package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.zzh;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzfl extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f5714f;
    final long g;
    private final int h;
    private final List<zzh> i;
    private static final List<zzh> j = Collections.emptyList();
    public static final Parcelable.Creator<zzfl> CREATOR = new c1();

    public zzfl(long j2, long j3, int i, List<zzh> list) {
        this.f5714f = j2;
        this.g = j3;
        this.h = i;
        this.i = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 2, this.f5714f);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 5, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
