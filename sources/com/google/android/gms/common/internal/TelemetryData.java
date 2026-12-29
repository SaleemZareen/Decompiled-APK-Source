package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new x();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4997f;
    private List<MethodInvocation> g;

    public TelemetryData(int i, List<MethodInvocation> list) {
        this.f4997f = i;
        this.g = list;
    }

    public final int W1() {
        return this.f4997f;
    }

    public final List<MethodInvocation> X1() {
        return this.g;
    }

    public final void Y1(MethodInvocation methodInvocation) {
        if (this.g == null) {
            this.g = new ArrayList();
        }
        this.g.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4997f);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
