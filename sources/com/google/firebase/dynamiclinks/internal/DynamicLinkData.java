package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLinkData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DynamicLinkData> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f9054f;
    private String g;
    private int h;
    private long i;
    private Bundle j;
    private Uri k;

    public DynamicLinkData(String str, String str2, int i, long j, Bundle bundle, Uri uri) {
        this.i = 0L;
        this.j = null;
        this.f9054f = str;
        this.g = str2;
        this.h = i;
        this.i = j;
        this.j = bundle;
        this.k = uri;
    }

    public final long W1() {
        return this.i;
    }

    public final void X1(long j) {
        this.i = j;
    }

    public final String Y1() {
        return this.g;
    }

    public final Bundle Z1() {
        Bundle bundle = this.j;
        return bundle == null ? new Bundle() : bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f9054f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 5, Z1(), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 6, this.k, i, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
