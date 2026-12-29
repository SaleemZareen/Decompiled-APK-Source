package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class UserMetadata extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserMetadata> CREATOR = new zzt();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5157f;
    private final String g;
    private final String h;
    private final boolean i;
    private final String j;

    public UserMetadata(String str, String str2, String str3, boolean z, String str4) {
        this.f5157f = str;
        this.g = str2;
        this.h = str3;
        this.i = z;
        this.j = str4;
    }

    public String toString() {
        return String.format("Permission ID: '%s', Display Name: '%s', Picture URL: '%s', Authenticated User: %b, Email: '%s'", this.f5157f, this.g, this.h, Boolean.valueOf(this.i), this.j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5157f, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.i);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 6, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
