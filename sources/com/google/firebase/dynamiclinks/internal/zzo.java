package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f9061f;
    private final Uri g;
    private final List<zzr> h;

    public zzo(Uri uri, Uri uri2, List<zzr> list) {
        this.f9061f = uri;
        this.g = uri2;
        this.h = list;
    }

    public final Uri W1() {
        return this.g;
    }

    public final Uri X1() {
        return this.f9061f;
    }

    public final List<zzr> Y1() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, X1(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 2, W1(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 3, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
