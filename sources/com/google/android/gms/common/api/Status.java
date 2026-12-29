package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements h, ReflectedParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4766f;
    private final int g;
    private final String h;
    private final PendingIntent i;
    private final ConnectionResult j;
    public static final Status k = new Status(0);
    public static final Status l = new Status(14);
    public static final Status m = new Status(8);
    public static final Status n = new Status(15);
    public static final Status o = new Status(16);
    public static final Parcelable.Creator<Status> CREATOR = new q();

    public Status(int i) {
        this(i, (String) null);
    }

    Status(int i, int i2, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f4766f = i;
        this.g = i2;
        this.h = str;
        this.i = pendingIntent;
        this.j = connectionResult;
    }

    @Override // com.google.android.gms.common.api.h
    @CanIgnoreReturnValue
    public Status I0() {
        return this;
    }

    public ConnectionResult W1() {
        return this.j;
    }

    @ResultIgnorabilityUnspecified
    public int X1() {
        return this.g;
    }

    public String Y1() {
        return this.h;
    }

    public boolean Z1() {
        return this.i != null;
    }

    @CheckReturnValue
    public boolean a2() {
        return this.g <= 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f4766f == status.f4766f && this.g == status.g && com.google.android.gms.common.internal.n.b(this.h, status.h) && com.google.android.gms.common.internal.n.b(this.i, status.i) && com.google.android.gms.common.internal.n.b(this.j, status.j);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.n.c(Integer.valueOf(this.f4766f), Integer.valueOf(this.g), this.h, this.i, this.j);
    }

    public String toString() {
        com.google.android.gms.common.internal.n.a aVarD = com.google.android.gms.common.internal.n.d(this);
        aVarD.a("statusCode", zza());
        aVarD.a("resolution", this.i);
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, X1());
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, W1(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS, this.f4766f);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public boolean x() {
        return this.g == 16;
    }

    public final String zza() {
        String str = this.h;
        return str != null ? str : b.getStatusCodeString(this.g);
    }

    public Status(int i, String str) {
        this(1, i, str, null, null);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this(1, i, str, pendingIntent, null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    @Deprecated
    public Status(ConnectionResult connectionResult, String str, int i) {
        this(1, i, str, connectionResult.Y1(), connectionResult);
    }
}
