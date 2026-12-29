package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new d7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Contents f5735f;
    private final Boolean g;
    private final int h;

    public zzo(Contents contents, Boolean bool, int i) {
        this.f5735f = contents;
        this.g = bool;
        this.h = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, this.f5735f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.d(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public zzo(int i, boolean z) {
        this(null, Boolean.FALSE, i);
    }
}
