package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.w1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new d0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5128f;
    private final w g;
    private final boolean h;
    private final boolean i;

    zzs(String str, IBinder iBinder, boolean z, boolean z2) {
        this.f5128f = str;
        x xVar = null;
        if (iBinder != null) {
            try {
                com.google.android.gms.dynamic.b bVarZzd = w1.y2(iBinder).zzd();
                byte[] bArr = bVarZzd == null ? null : (byte[]) com.google.android.gms.dynamic.d.z2(bVarZzd);
                if (bArr != null) {
                    xVar = new x(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e2) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e2);
            }
        }
        this.g = xVar;
        this.h = z;
        this.i = z2;
    }

    zzs(String str, w wVar, boolean z, boolean z2) {
        this.f5128f = str;
        this.g = wVar;
        this.h = z;
        this.i = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f5128f, false);
        w wVar = this.g;
        if (wVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            wVar = null;
        }
        com.google.android.gms.common.internal.safeparcel.a.m(parcel, 2, wVar, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 3, this.h);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
