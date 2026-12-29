package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new p();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4765f;
    private final String g;

    Scope(int i, String str) {
        com.google.android.gms.common.internal.p.h(str, "scopeUri must not be null or empty");
        this.f4765f = i;
        this.g = str;
    }

    public String W1() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.g.equals(((Scope) obj).g);
        }
        return false;
    }

    public int hashCode() {
        return this.g.hashCode();
    }

    public String toString() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4765f);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, W1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
