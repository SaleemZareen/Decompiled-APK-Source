package com.google.android.gms.internal.auth;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class d0 extends l0 {
    d0(h0 h0Var, String str, Long l, boolean z) {
        super(h0Var, str, l, true, null);
    }

    @Override // com.google.android.gms.internal.auth.l0
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            Log.e("PhenotypeFlag", "Invalid long value for " + super.c() + ": " + ((String) obj));
            return null;
        }
    }
}
