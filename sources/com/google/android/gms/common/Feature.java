package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new p();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4752f;

    @Deprecated
    private final int g;
    private final long h;

    public Feature(String str, int i, long j) {
        this.f4752f = str;
        this.g = i;
        this.h = j;
    }

    public Feature(String str, long j) {
        this.f4752f = str;
        this.h = j;
        this.g = -1;
    }

    public String W1() {
        return this.f4752f;
    }

    public long X1() {
        long j = this.h;
        return j == -1 ? this.g : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((W1() != null && W1().equals(feature.W1())) || (W1() == null && feature.W1() == null)) && X1() == feature.X1()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.n.c(W1(), Long.valueOf(X1()));
    }

    public final String toString() {
        com.google.android.gms.common.internal.n.a aVarD = com.google.android.gms.common.internal.n.d(this);
        aVarD.a("name", W1());
        aVarD.a("version", Long.valueOf(X1()));
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, W1(), false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, X1());
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
