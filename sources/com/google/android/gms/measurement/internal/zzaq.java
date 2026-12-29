package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaq extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzaq> CREATOR = new q();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f7188f;

    zzaq(Bundle bundle) {
        this.f7188f = bundle;
    }

    final Object W1(String str) {
        return this.f7188f.get(str);
    }

    final Long X1(String str) {
        return Long.valueOf(this.f7188f.getLong("value"));
    }

    final Double Y1(String str) {
        return Double.valueOf(this.f7188f.getDouble("value"));
    }

    final String Z1(String str) {
        return this.f7188f.getString(str);
    }

    public final int a2() {
        return this.f7188f.size();
    }

    public final Bundle b2() {
        return new Bundle(this.f7188f);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new p(this);
    }

    public final String toString() {
        return this.f7188f.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 2, b2(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
