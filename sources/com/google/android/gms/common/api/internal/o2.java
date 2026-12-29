package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o2 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.h f4896f;
    final /* synthetic */ r2 g;

    o2(r2 r2Var, com.google.android.gms.common.api.h hVar) {
        this.g = r2Var;
        this.f4896f = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.api.d dVar;
        try {
            try {
                ThreadLocal<Boolean> threadLocal = BasePendingResult.p;
                threadLocal.set(Boolean.TRUE);
                com.google.android.gms.common.api.k kVar = this.g.f4904f;
                com.google.android.gms.common.internal.p.k(kVar);
                com.google.android.gms.common.api.e eVarB = kVar.b(this.f4896f);
                r2 r2Var = this.g;
                r2Var.l.sendMessage(r2Var.l.obtainMessage(0, eVarB));
                threadLocal.set(Boolean.FALSE);
                r2 r2Var2 = this.g;
                r2.j(this.f4896f);
                dVar = (com.google.android.gms.common.api.d) this.g.k.get();
                if (dVar == null) {
                    return;
                }
            } catch (RuntimeException e2) {
                r2 r2Var3 = this.g;
                r2Var3.l.sendMessage(r2Var3.l.obtainMessage(1, e2));
                BasePendingResult.p.set(Boolean.FALSE);
                r2 r2Var4 = this.g;
                r2.j(this.f4896f);
                dVar = (com.google.android.gms.common.api.d) this.g.k.get();
                if (dVar == null) {
                    return;
                }
            }
            dVar.t(this.g);
        } catch (Throwable th) {
            BasePendingResult.p.set(Boolean.FALSE);
            r2 r2Var5 = this.g;
            r2.j(this.f4896f);
            com.google.android.gms.common.api.d dVar2 = (com.google.android.gms.common.api.d) this.g.k.get();
            if (dVar2 != null) {
                dVar2.t(this.g);
            }
            throw th;
        }
    }
}
