package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new l1();
    static final Scope[] t = new Scope[0];
    static final Feature[] u = new Feature[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4994f;
    final int g;
    final int h;
    String i;
    IBinder j;
    Scope[] k;
    Bundle l;
    Account m;
    Feature[] n;
    Feature[] o;
    final boolean p;
    final int q;
    boolean r;
    private final String s;

    GetServiceRequest(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z, int i4, boolean z2, String str2) {
        scopeArr = scopeArr == null ? t : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        featureArr = featureArr == null ? u : featureArr;
        featureArr2 = featureArr2 == null ? u : featureArr2;
        this.f4994f = i;
        this.g = i2;
        this.h = i3;
        if ("com.google.android.gms".equals(str)) {
            this.i = "com.google.android.gms";
        } else {
            this.i = str;
        }
        if (i < 2) {
            this.m = iBinder != null ? a.z2(i.a.y2(iBinder)) : null;
        } else {
            this.j = iBinder;
            this.m = account;
        }
        this.k = scopeArr;
        this.l = bundle;
        this.n = featureArr;
        this.o = featureArr2;
        this.p = z;
        this.q = i4;
        this.r = z2;
        this.s = str2;
    }

    public Bundle W1() {
        return this.l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        l1.a(this, parcel, i);
    }

    public final String zza() {
        return this.s;
    }
}
