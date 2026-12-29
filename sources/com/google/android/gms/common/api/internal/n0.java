package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class n0 extends com.google.android.gms.signin.internal.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WeakReference<s0> f4878f;

    n0(s0 s0Var) {
        this.f4878f = new WeakReference<>(s0Var);
    }

    @Override // com.google.android.gms.signin.internal.e
    public final void A0(zak zakVar) {
        s0 s0Var = this.f4878f.get();
        if (s0Var == null) {
            return;
        }
        s0Var.f4906a.o(new m0(this, s0Var, s0Var, zakVar));
    }
}
