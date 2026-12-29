package com.google.android.gms.internal.auth;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class e0 extends l0 {
    e0(h0 h0Var, String str, Boolean bool, boolean z) {
        super(h0Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.l0
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (j.f5282c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (j.f5283d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
