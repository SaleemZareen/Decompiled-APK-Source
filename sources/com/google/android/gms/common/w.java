package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.s0;
import com.google.android.gms.common.internal.w1;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class w extends w1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5124f;

    protected w(byte[] bArr) {
        com.google.android.gms.common.internal.p.a(bArr.length == 25);
        this.f5124f = Arrays.hashCode(bArr);
    }

    protected static byte[] z2(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    abstract byte[] A2();

    public final boolean equals(Object obj) {
        com.google.android.gms.dynamic.b bVarZzd;
        if (obj != null && (obj instanceof s0)) {
            try {
                s0 s0Var = (s0) obj;
                if (s0Var.zzc() == this.f5124f && (bVarZzd = s0Var.zzd()) != null) {
                    return Arrays.equals(A2(), (byte[]) com.google.android.gms.dynamic.d.z2(bVarZzd));
                }
                return false;
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5124f;
    }

    @Override // com.google.android.gms.common.internal.s0
    public final int zzc() {
        return this.f5124f;
    }

    @Override // com.google.android.gms.common.internal.s0
    public final com.google.android.gms.dynamic.b zzd() {
        return com.google.android.gms.dynamic.d.A2(A2());
    }
}
