package com.google.android.gms.internal.auth;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class g0 extends l0 {
    g0(h0 h0Var, String str, Object obj, boolean z, z4 z4Var, byte[] bArr) {
        super(h0Var, "getTokenRefactor__blocked_packages", obj, true, null);
    }

    @Override // com.google.android.gms.internal.auth.l0
    final Object a(Object obj) {
        try {
            return w4.j(Base64.decode((String) obj, 3));
        } catch (IOException | IllegalArgumentException unused) {
            Log.e("PhenotypeFlag", "Invalid byte[] value for " + super.c() + ": " + ((String) obj));
            return null;
        }
    }
}
