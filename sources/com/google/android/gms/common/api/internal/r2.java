package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.h;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class r2<R extends com.google.android.gms.common.api.h> extends com.google.android.gms.common.api.l<R> implements com.google.android.gms.common.api.i<R> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.gms.common.api.k<? super R, ? extends com.google.android.gms.common.api.h> f4904f;
    private r2<? extends com.google.android.gms.common.api.h> g;
    private volatile com.google.android.gms.common.api.j<? super R> h;
    private final Object i;
    private Status j;
    private final WeakReference<com.google.android.gms.common.api.d> k;
    private final p2 l;

    private final void f(Status status) {
        synchronized (this.i) {
            this.j = status;
            g(status);
        }
    }

    private final void g(Status status) {
        synchronized (this.i) {
            com.google.android.gms.common.api.k<? super R, ? extends com.google.android.gms.common.api.h> kVar = this.f4904f;
            if (kVar != null) {
                kVar.a(status);
                com.google.android.gms.common.internal.p.l(status, "onFailure must not return null");
                r2<? extends com.google.android.gms.common.api.h> r2Var = this.g;
                com.google.android.gms.common.internal.p.k(r2Var);
                r2Var.f(status);
            } else if (h()) {
                com.google.android.gms.common.api.j<? super R> jVar = this.h;
                com.google.android.gms.common.internal.p.k(jVar);
                jVar.a(status);
            }
        }
    }

    private final boolean h() {
        return (this.h == null || this.k.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(com.google.android.gms.common.api.h hVar) {
        if (hVar instanceof com.google.android.gms.common.api.g) {
            try {
                ((com.google.android.gms.common.api.g) hVar).b();
            } catch (RuntimeException e2) {
                String strValueOf = String.valueOf(hVar);
                String.valueOf(strValueOf).length();
                Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(strValueOf)), e2);
            }
        }
    }

    final void e() {
        this.h = null;
    }

    @Override // com.google.android.gms.common.api.i
    public final void i(R r) {
        synchronized (this.i) {
            if (!r.I0().a2()) {
                f(r.I0());
                j(r);
            } else if (this.f4904f != null) {
                g2.a().submit(new o2(this, r));
            } else if (h()) {
                com.google.android.gms.common.api.j<? super R> jVar = this.h;
                com.google.android.gms.common.internal.p.k(jVar);
                jVar.b(r);
            }
        }
    }
}
