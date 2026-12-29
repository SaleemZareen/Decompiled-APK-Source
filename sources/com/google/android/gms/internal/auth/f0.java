package com.google.android.gms.internal.auth;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class f0 extends l0 {
    f0(h0 h0Var, String str, Double d2, boolean z) {
        super(h0Var, str, d2, true, null);
    }

    @Override // com.google.android.gms.internal.auth.l0
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            Log.e("PhenotypeFlag", "Invalid double value for " + super.c() + ": " + ((String) obj));
            return null;
        }
    }
}
